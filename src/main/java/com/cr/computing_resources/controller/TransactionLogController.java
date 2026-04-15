package com.cr.computing_resources.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.entity.TransactionLog;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.TransactionLogService;
import com.cr.computing_resources.vo.TransactionLogVO;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transaction")
public class TransactionLogController {

    private final TransactionLogService transactionLogService;

    public TransactionLogController(TransactionLogService transactionLogService) {
        this.transactionLogService = transactionLogService;
    }

    @GetMapping("/list")
    @RequireRole("ADMIN")
    public Result<List<TransactionLogVO>> list() {
        List<TransactionLog> logs = transactionLogService.list();
        List<TransactionLogVO> vos = logs.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<TransactionLogVO> detail(@PathVariable String id) {
        TransactionLog log = transactionLogService.getById(id);
        if (log == null) {
            throw new BusinessException("资金流水记录不存在");
        }
        return Result.success(convertToVO(log));
    }

    @GetMapping("/listByUser/{userId}")
    @RequireRole({"ADMIN", "USER"})
    public Result<List<TransactionLogVO>> listByUser(@PathVariable Integer userId) {
        List<TransactionLog> logs = transactionLogService.list(
                new QueryWrapper<TransactionLog>().eq("user_id", userId)
        );
        List<TransactionLogVO> vos = logs.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/listByType/{transType}")
    @RequireRole("ADMIN")
    public Result<List<TransactionLogVO>> listByType(@PathVariable Integer transType) {
        List<TransactionLog> logs = transactionLogService.list(
                new QueryWrapper<TransactionLog>().eq("trans_type", transType)
        );
        List<TransactionLogVO> vos = logs.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    private TransactionLogVO convertToVO(TransactionLog log) {
        TransactionLogVO vo = new TransactionLogVO();
        BeanUtils.copyProperties(log, vo);
        return vo;
    }
}
