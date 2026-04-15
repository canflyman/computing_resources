package com.cr.computing_resources.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.dto.ConsumeStartDTO;
import com.cr.computing_resources.entity.*;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.*;
import com.cr.computing_resources.vo.ConsumeVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/consume")
public class ConsumeController {

    private final ConsumeService consumeService;
    private final UserService userService;
    private final EquipmentService equipmentService;
    private final ReservationService reservationService;
    private final RuleService ruleService;
    private final TransactionLogService transactionLogService;

    public ConsumeController(ConsumeService consumeService,
                             UserService userService,
                             EquipmentService equipmentService,
                             ReservationService reservationService,
                             RuleService ruleService,
                             TransactionLogService transactionLogService) {
        this.consumeService = consumeService;
        this.userService = userService;
        this.equipmentService = equipmentService;
        this.reservationService = reservationService;
        this.ruleService = ruleService;
        this.transactionLogService = transactionLogService;
    }

    @GetMapping("/list")
    @RequireRole("ADMIN")
    public Result<List<ConsumeVO>> list() {
        List<Consume> list = consumeService.list();
        List<ConsumeVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<ConsumeVO> detail(@PathVariable String id) {
        Consume consume = consumeService.getById(id);
        if (consume == null) {
            throw new BusinessException("消费记录不存在");
        }
        return Result.success(convertToVO(consume));
    }

    @GetMapping("/listByUser/{userId}")
    @RequireRole({"ADMIN", "USER"})
    public Result<List<ConsumeVO>> listByUser(@PathVariable Integer userId) {
        List<Consume> list = consumeService.list(
                new QueryWrapper<Consume>().eq("user_id", userId)
        );
        List<ConsumeVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/listByEquipment/{equipmentId}")
    @RequireRole("ADMIN")
    public Result<List<ConsumeVO>> listByEquipment(@PathVariable String equipmentId) {
        List<Consume> list = consumeService.list(
                new QueryWrapper<Consume>().eq("equipment_id", equipmentId)
        );
        List<ConsumeVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @PostMapping("/start")
    @RequireRole({"ADMIN", "USER"})
    public Result<ConsumeVO> start(@Valid @RequestBody ConsumeStartDTO dto) {
        User user = userService.getById(dto.getUserId());
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (user.getUserStatus() != 1) {
            throw new BusinessException("用户账号已挂失，无法开始租赁");
        }

        Equipment equipment = equipmentService.getById(dto.getEquipmentId());
        if (equipment == null) {
            throw new BusinessException("设备不存在");
        }

        Reservation reservation = reservationService.getById(dto.getReservationId());
        if (reservation == null) {
            throw new BusinessException("预约记录不存在");
        }
        if (!reservation.getUserId().equals(dto.getUserId())) {
            throw new BusinessException("该预约不属于当前用户");
        }
        if (reservation.getReservationValid() != 1) {
            throw new BusinessException("预约已失效，无法开始租赁");
        }
        if (LocalDateTime.now().isBefore(reservation.getReservationStart())) {
            throw new BusinessException("预约尚未开始，无法提前使用");
        }
        reservation.setReservationValid(0);
        reservationService.updateById(reservation);

        Consume existing = consumeService.getById(dto.getConsumeId());
        if (existing != null) {
            throw new BusinessException("消费记录编号已存在");
        }

        long existByReservation = consumeService.count(
                new QueryWrapper<Consume>().eq("reservation_id", dto.getReservationId())
        );
        if (existByReservation > 0) {
            throw new BusinessException("该预约记录已存在关联的消费记录，不可重复租赁");
        }

        Consume consume = new Consume();
        BeanUtils.copyProperties(dto, consume);
        consume.setConsumeStart(LocalDateTime.now());
        consume.setConsumeAmount(null);
        consumeService.save(consume);

        return Result.success(convertToVO(consume));
    }

    @PostMapping("/end")
    @RequireRole({"ADMIN", "USER"})
    public Result<ConsumeVO> end(@RequestParam String consumeId) {
        Consume consume = consumeService.getById(consumeId);
        if (consume == null) {
            throw new BusinessException("消费记录不存在");
        }
        if (consume.getConsumeEnd() != null) {
            throw new BusinessException("该租赁已结束并结算，请勿重复操作");
        }

        Equipment equipment = equipmentService.getById(consume.getEquipmentId());
        if (equipment == null) {
            throw new BusinessException("设备不存在");
        }

        Rule rule = ruleService.getOne(
                new QueryWrapper<Rule>().eq("equipment_type", equipment.getEquipmentType())
        );
        if (rule == null) {
            throw new BusinessException("该设备类型暂无计费规则，无法结算");
        }

        LocalDateTime endTime = LocalDateTime.now();
        Duration duration = Duration.between(consume.getConsumeStart(), endTime);
        double hours = duration.toMinutes() / 60.0;
        if (hours < 1) {
            hours = 1;
        }
        BigDecimal amount = rule.getRuleRate()
                .multiply(BigDecimal.valueOf(hours))
                .setScale(2, RoundingMode.HALF_UP);

        User user = userService.getById(consume.getUserId());
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (user.getUserBalance().compareTo(amount) < 0) {
            throw new BusinessException("用户余额不足，请先充值");
        }

        user.setUserBalance(user.getUserBalance().subtract(amount));
        userService.updateById(user);

        consume.setConsumeEnd(endTime);
        consume.setConsumeAmount(amount);
        consumeService.updateById(consume);

        TransactionLog log = new TransactionLog();
        log.setLogId(System.currentTimeMillis() + String.valueOf((int) (Math.random() * 1000)));
        log.setUserId(consume.getUserId());
        log.setTransType(2);
        log.setTransAmount(amount);
        log.setTransTime(LocalDateTime.now());
        transactionLogService.save(log);

        return Result.success(convertToVO(consume));
    }

    private ConsumeVO convertToVO(Consume consume) {
        ConsumeVO vo = new ConsumeVO();
        BeanUtils.copyProperties(consume, vo);

        vo.setSshCommand("ssh user" + consume.getUserId() + "@gpu-" + consume.getEquipmentId() + ".cluster.local");
        vo.setSshPassword(consume.getConsumeId().substring(Math.max(0, consume.getConsumeId().length() - 8)));

        if (consume.getConsumeEnd() == null && consume.getConsumeStart() != null) {
            Equipment equipment = equipmentService.getById(consume.getEquipmentId());
            if (equipment != null) {
                Rule rule = ruleService.getOne(
                        new QueryWrapper<Rule>().eq("equipment_type", equipment.getEquipmentType())
                );
                if (rule != null) {
                    Duration duration = Duration.between(consume.getConsumeStart(), LocalDateTime.now());
                    double hours = duration.toMinutes() / 60.0;
                    if (hours < 1) {
                        hours = 1;
                    }
                    BigDecimal currentAmount = rule.getRuleRate()
                            .multiply(BigDecimal.valueOf(hours))
                            .setScale(2, RoundingMode.HALF_UP);
                    vo.setCurrentAmount(currentAmount);
                }
            }
        }
        return vo;
    }
}
