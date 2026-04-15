package com.cr.computing_resources.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.dto.MaintenanceAddDTO;
import com.cr.computing_resources.dto.MaintenanceUpdateDTO;
import com.cr.computing_resources.entity.Equipment;
import com.cr.computing_resources.entity.Inspector;
import com.cr.computing_resources.entity.Maintenance;
import com.cr.computing_resources.entity.Request;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.EquipmentService;
import com.cr.computing_resources.service.InspectorService;
import com.cr.computing_resources.service.MaintenanceService;
import com.cr.computing_resources.service.RequestService;
import com.cr.computing_resources.vo.MaintenanceVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final RequestService requestService;
    private final EquipmentService equipmentService;
    private final InspectorService inspectorService;

    public MaintenanceController(MaintenanceService maintenanceService,
                                 RequestService requestService,
                                 EquipmentService equipmentService,
                                 InspectorService inspectorService) {
        this.maintenanceService = maintenanceService;
        this.requestService = requestService;
        this.equipmentService = equipmentService;
        this.inspectorService = inspectorService;
    }

    @GetMapping("/list")
    @RequireRole("ADMIN")
    public Result<List<MaintenanceVO>> list() {
        List<Maintenance> list = maintenanceService.list();
        List<MaintenanceVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<MaintenanceVO> detail(@PathVariable String id) {
        Maintenance maintenance = maintenanceService.getById(id);
        if (maintenance == null) {
            throw new BusinessException("维修记录不存在");
        }
        return Result.success(convertToVO(maintenance));
    }

    @GetMapping("/listByRequest/{requestId}")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<List<MaintenanceVO>> listByRequest(@PathVariable String requestId) {
        List<Maintenance> list = maintenanceService.list(
                new QueryWrapper<Maintenance>().eq("request_id", requestId)
        );
        List<MaintenanceVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/listByEquipment/{equipmentId}")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<List<MaintenanceVO>> listByEquipment(@PathVariable String equipmentId) {
        List<Maintenance> list = maintenanceService.list(
                new QueryWrapper<Maintenance>().eq("equipment_id", equipmentId)
        );
        List<MaintenanceVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/listByMaintainer/{maintainerId}")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<List<MaintenanceVO>> listByMaintainer(@PathVariable Integer maintainerId) {
        List<Maintenance> list = maintenanceService.list(
                new QueryWrapper<Maintenance>().eq("maintainer_id", maintainerId)
        );
        List<MaintenanceVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @PostMapping("/add")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<Void> add(@Valid @RequestBody MaintenanceAddDTO dto) {
        Request request = requestService.getById(dto.getRequestId());
        if (request == null) {
            throw new BusinessException("关联报修单不存在");
        }
        if (request.getRequestStatus() != 1) {
            throw new BusinessException("报修单尚未审批通过，无法创建维修记录");
        }

        Equipment equipment = equipmentService.getById(dto.getEquipmentId());
        if (equipment == null) {
            throw new BusinessException("设备不存在");
        }

        Inspector inspector = inspectorService.getById(dto.getMaintainerId());
        if (inspector == null) {
            throw new BusinessException("负责维修人员不存在");
        }

        Maintenance existing = maintenanceService.getById(dto.getMaintenanceId());
        if (existing != null) {
            throw new BusinessException("维修归档编号已存在");
        }

        Maintenance maintenance = new Maintenance();
        BeanUtils.copyProperties(dto, maintenance);
        maintenance.setMaintenanceTime(LocalDateTime.now());
        maintenanceService.save(maintenance);
        return Result.success();
    }

    @PutMapping("/update")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<Void> update(@Valid @RequestBody MaintenanceUpdateDTO dto) {
        Maintenance maintenance = maintenanceService.getById(dto.getMaintenanceId());
        if (maintenance == null) {
            throw new BusinessException("维修记录不存在");
        }
        maintenance.setMaintenanceResult(dto.getMaintenanceResult());
        maintenance.setMaintenanceTime(LocalDateTime.now());
        maintenanceService.updateById(maintenance);

        // 维修完成后设备恢复为正常运行
        Equipment equipment = equipmentService.getById(maintenance.getEquipmentId());
        if (equipment != null) {
            equipment.setEquipmentStatus(1);
            equipmentService.updateById(equipment);
        }

        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    @RequireRole("ADMIN")
    public Result<Void> delete(@PathVariable String id) {
        Maintenance maintenance = maintenanceService.getById(id);
        if (maintenance == null) {
            throw new BusinessException("维修记录不存在");
        }
        maintenanceService.removeById(id);
        return Result.success();
    }

    private MaintenanceVO convertToVO(Maintenance maintenance) {
        MaintenanceVO vo = new MaintenanceVO();
        BeanUtils.copyProperties(maintenance, vo);
        return vo;
    }
}
