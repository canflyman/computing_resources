package com.cr.computing_resources.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.dto.EquipmentAddDTO;
import com.cr.computing_resources.dto.EquipmentUpdateDTO;
import com.cr.computing_resources.entity.Equipment;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.EquipmentService;
import com.cr.computing_resources.vo.EquipmentVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @GetMapping("/list")
    public Result<List<EquipmentVO>> list() {
        List<Equipment> list = equipmentService.list();
        List<EquipmentVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<EquipmentVO> detail(@PathVariable String id) {
        Equipment equipment = equipmentService.getById(id);
        if (equipment == null) {
            throw new BusinessException("设备不存在");
        }
        return Result.success(convertToVO(equipment));
    }

    @GetMapping("/listByStatus/{status}")
    public Result<List<EquipmentVO>> listByStatus(@PathVariable Integer status) {
        List<Equipment> list = equipmentService.list(
                new QueryWrapper<Equipment>().eq("equipment_status", status)
        );
        List<EquipmentVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/listByType/{type}")
    public Result<List<EquipmentVO>> listByType(@PathVariable String type) {
        List<Equipment> list = equipmentService.list(
                new QueryWrapper<Equipment>().eq("equipment_type", type)
        );
        List<EquipmentVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @PostMapping("/add")
    @RequireRole("ADMIN")
    public Result<Void> add(@Valid @RequestBody EquipmentAddDTO dto) {
        Equipment existing = equipmentService.getById(dto.getEquipmentId());
        if (existing != null) {
            throw new BusinessException("设备资产编号已存在");
        }
        Equipment equipment = new Equipment();
        BeanUtils.copyProperties(dto, equipment);
        equipmentService.save(equipment);
        return Result.success();
    }

    @PutMapping("/update")
    @RequireRole("ADMIN")
    public Result<Void> update(@Valid @RequestBody EquipmentUpdateDTO dto) {
        Equipment existing = equipmentService.getById(dto.getEquipmentId());
        if (existing == null) {
            throw new BusinessException("设备不存在");
        }
        Equipment equipment = new Equipment();
        BeanUtils.copyProperties(dto, equipment);
        equipmentService.updateById(equipment);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    @RequireRole("ADMIN")
    public Result<Void> delete(@PathVariable String id) {
        Equipment existing = equipmentService.getById(id);
        if (existing == null) {
            throw new BusinessException("设备不存在");
        }
        equipmentService.removeById(id);
        return Result.success();
    }

    private EquipmentVO convertToVO(Equipment equipment) {
        EquipmentVO vo = new EquipmentVO();
        BeanUtils.copyProperties(equipment, vo);
        return vo;
    }
}
