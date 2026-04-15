package com.cr.computing_resources.controller;

import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.dto.InspectorAddDTO;
import com.cr.computing_resources.dto.InspectorLoginDTO;
import com.cr.computing_resources.dto.InspectorUpdateDTO;
import com.cr.computing_resources.entity.Inspector;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.InspectorService;
import com.cr.computing_resources.util.JwtUtil;
import com.cr.computing_resources.vo.InspectorVO;
import com.cr.computing_resources.vo.LoginResultVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inspector")
public class InspectorController {

    private final InspectorService inspectorService;

    public InspectorController(InspectorService inspectorService) {
        this.inspectorService = inspectorService;
    }

    @PostMapping("/login")
    public Result<LoginResultVO<InspectorVO>> login(@Valid @RequestBody InspectorLoginDTO dto) {
        Inspector inspector = inspectorService.getOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Inspector>().eq("inspector_phone", dto.getInspectorPhone())
        );
        if (inspector == null || !inspector.getInspectorPassword().equals(dto.getInspectorPassword())) {
            throw new BusinessException("账号或密码错误");
        }
        String token = JwtUtil.generateToken(inspector.getInspectorId(), "INSPECTOR");
        InspectorVO vo = convertToVO(inspector);
        return Result.success(new LoginResultVO<>(token, vo));
    }

    @GetMapping("/list")
    @RequireRole("ADMIN")
    public Result<List<InspectorVO>> list() {
        List<Inspector> inspectors = inspectorService.list();
        List<InspectorVO> vos = inspectors.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<InspectorVO> detail(@PathVariable Integer id) {
        Inspector inspector = inspectorService.getById(id);
        if (inspector == null) {
            throw new BusinessException("检修人员不存在");
        }
        return Result.success(convertToVO(inspector));
    }

    @PostMapping("/add")
    @RequireRole("ADMIN")
    public Result<Void> add(@Valid @RequestBody InspectorAddDTO dto) {
        Inspector inspector = new Inspector();
        BeanUtils.copyProperties(dto, inspector);
        inspectorService.save(inspector);
        return Result.success();
    }

    @PutMapping("/update")
    @RequireRole("ADMIN")
    public Result<Void> update(@Valid @RequestBody InspectorUpdateDTO dto) {
        Inspector existing = inspectorService.getById(dto.getInspectorId());
        if (existing == null) {
            throw new BusinessException("检修人员不存在");
        }
        Inspector inspector = new Inspector();
        BeanUtils.copyProperties(dto, inspector);
        if (dto.getInspectorPassword() == null || dto.getInspectorPassword().isBlank()) {
            inspector.setInspectorPassword(null);
        }
        inspectorService.updateById(inspector);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    @RequireRole("ADMIN")
    public Result<Void> delete(@PathVariable Integer id) {
        Inspector existing = inspectorService.getById(id);
        if (existing == null) {
            throw new BusinessException("检修人员不存在");
        }
        inspectorService.removeById(id);
        return Result.success();
    }

    private InspectorVO convertToVO(Inspector inspector) {
        InspectorVO vo = new InspectorVO();
        BeanUtils.copyProperties(inspector, vo);
        return vo;
    }
}
