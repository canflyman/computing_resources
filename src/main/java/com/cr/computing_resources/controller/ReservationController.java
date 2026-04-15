package com.cr.computing_resources.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.dto.ReservationCreateDTO;
import com.cr.computing_resources.entity.Equipment;
import com.cr.computing_resources.entity.Reservation;
import com.cr.computing_resources.entity.User;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.EquipmentService;
import com.cr.computing_resources.service.ReservationService;
import com.cr.computing_resources.service.UserService;
import com.cr.computing_resources.vo.ReservationVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reservation")
public class ReservationController {

    private final ReservationService reservationService;
    private final UserService userService;
    private final EquipmentService equipmentService;

    public ReservationController(ReservationService reservationService,
                                 UserService userService,
                                 EquipmentService equipmentService) {
        this.reservationService = reservationService;
        this.userService = userService;
        this.equipmentService = equipmentService;
    }

    @GetMapping("/list")
    @RequireRole("ADMIN")
    public Result<List<ReservationVO>> list() {
        List<Reservation> list = reservationService.list();
        List<ReservationVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<ReservationVO> detail(@PathVariable String id) {
        Reservation reservation = reservationService.getById(id);
        if (reservation == null) {
            throw new BusinessException("预约记录不存在");
        }
        return Result.success(convertToVO(reservation));
    }

    @GetMapping("/listByUser/{userId}")
    @RequireRole({"ADMIN", "USER"})
    public Result<List<ReservationVO>> listByUser(@PathVariable Integer userId) {
        List<Reservation> list = reservationService.list(
                new QueryWrapper<Reservation>().eq("user_id", userId)
        );
        List<ReservationVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/listByEquipment/{equipmentId}")
    @RequireRole("ADMIN")
    public Result<List<ReservationVO>> listByEquipment(@PathVariable String equipmentId) {
        List<Reservation> list = reservationService.list(
                new QueryWrapper<Reservation>().eq("equipment_id", equipmentId)
        );
        List<ReservationVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @PostMapping("/create")
    @RequireRole({"ADMIN", "USER"})
    public Result<ReservationVO> create(@Valid @RequestBody ReservationCreateDTO dto) {
        User user = userService.getById(dto.getUserId());
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if (user.getUserStatus() != 1) {
            throw new BusinessException("用户账号已挂失，无法预约");
        }

        Equipment equipment = equipmentService.getById(dto.getEquipmentId());
        if (equipment == null) {
            throw new BusinessException("设备不存在");
        }
        if (equipment.getEquipmentStatus() != 1) {
            throw new BusinessException("设备不在正常运行状态，无法预约");
        }

        Reservation existing = reservationService.getById(dto.getReservationId());
        if (existing != null) {
            throw new BusinessException("预约记录编号已存在");
        }

        if (dto.getReservationEnd().isBefore(dto.getReservationStart())) {
            throw new BusinessException("预约结束时间不能早于开始时间");
        }

        Reservation reservation = new Reservation();
        BeanUtils.copyProperties(dto, reservation);
        reservation.setReservationCode(String.format("%06d", new Random().nextInt(1000000)));
        reservation.setReservationValid(1);
        reservationService.save(reservation);

        return Result.success(convertToVO(reservation));
    }

    @PutMapping("/cancel/{id}")
    @RequireRole({"ADMIN", "USER"})
    public Result<Void> cancel(@PathVariable String id) {
        Reservation reservation = reservationService.getById(id);
        if (reservation == null) {
            throw new BusinessException("预约记录不存在");
        }
        if (reservation.getReservationValid() == 0) {
            throw new BusinessException("预约已失效，无需重复取消");
        }
        reservation.setReservationValid(0);
        reservationService.updateById(reservation);
        return Result.success();
    }

    @PostMapping("/verify")
    @RequireRole("ADMIN")
    public Result<ReservationVO> verify(@RequestParam String reservationId, @RequestParam String reservationCode) {
        Reservation reservation = reservationService.getById(reservationId);
        if (reservation == null) {
            throw new BusinessException("预约记录不存在");
        }
        if (!reservation.getReservationCode().equals(reservationCode)) {
            throw new BusinessException("核销码错误");
        }
        if (reservation.getReservationValid() == 0) {
            throw new BusinessException("预约已失效");
        }
        reservation.setReservationValid(0);
        reservationService.updateById(reservation);
        return Result.success(convertToVO(reservation));
    }

    private ReservationVO convertToVO(Reservation reservation) {
        ReservationVO vo = new ReservationVO();
        BeanUtils.copyProperties(reservation, vo);
        return vo;
    }
}
