package com.cr.computing_resources.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.dto.RequestSubmitDTO;
import com.cr.computing_resources.dto.RequestUpdateDTO;
import com.cr.computing_resources.entity.Equipment;
import com.cr.computing_resources.entity.Inspector;
import com.cr.computing_resources.entity.Maintenance;
import com.cr.computing_resources.entity.Request;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.EquipmentService;
import com.cr.computing_resources.service.InspectorService;
import com.cr.computing_resources.service.MaintenanceService;
import com.cr.computing_resources.service.RequestService;
import com.cr.computing_resources.vo.RequestVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/request")
public class RequestController {

    private final RequestService requestService;
    private final EquipmentService equipmentService;
    private final MaintenanceService maintenanceService;
    private final InspectorService inspectorService;

    public RequestController(RequestService requestService,
                             EquipmentService equipmentService,
                             MaintenanceService maintenanceService,
                             InspectorService inspectorService) {
        this.requestService = requestService;
        this.equipmentService = equipmentService;
        this.maintenanceService = maintenanceService;
        this.inspectorService = inspectorService;
    }

    @GetMapping("/list")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<List<RequestVO>> list() {
        List<Request> list = requestService.list();
        List<RequestVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<RequestVO> detail(@PathVariable String id) {
        Request request = requestService.getById(id);
        if (request == null) {
            throw new BusinessException("报修工单不存在");
        }
        return Result.success(convertToVO(request));
    }

    @GetMapping("/listByEquipment/{equipmentId}")
    @RequireRole("ADMIN")
    public Result<List<RequestVO>> listByEquipment(@PathVariable String equipmentId) {
        List<Request> list = requestService.list(
                new QueryWrapper<Request>().eq("equipment_id", equipmentId)
        );
        List<RequestVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/listByReporter/{reporterId}")
    @RequireRole({"ADMIN", "USER"})
    public Result<List<RequestVO>> listByReporter(@PathVariable Integer reporterId,
                                                   @RequestParam Integer reporterType) {
        List<Request> list = requestService.list(
                new QueryWrapper<Request>()
                        .eq("reporter_id", reporterId)
                        .eq("reporter_type", reporterType)
        );
        List<RequestVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @PostMapping("/submit")
    @RequireRole({"ADMIN", "USER"})
    public Result<Void> submit(@Valid @RequestBody RequestSubmitDTO dto) {
        Equipment equipment = equipmentService.getById(dto.getEquipmentId());
        if (equipment == null) {
            throw new BusinessException("设备不存在");
        }
        if (dto.getReporterType() != 1 && dto.getReporterType() != 2) {
            throw new BusinessException("发起人身份只能是 1(用户) 或 2(管理员)");
        }

        Request existing = requestService.getById(dto.getRequestId());
        if (existing != null) {
            throw new BusinessException("报修工单编号已存在");
        }

        Request request = new Request();
        BeanUtils.copyProperties(dto, request);
        request.setRequestCreateTime(LocalDateTime.now());
        request.setRequestUpdateTime(LocalDateTime.now());
        request.setRequestStatus(0);
        requestService.save(request);
        return Result.success();
    }

    @PutMapping("/update")
    @RequireRole({"ADMIN", "USER"})
    public Result<Void> update(@Valid @RequestBody RequestUpdateDTO dto) {
        Request request = requestService.getById(dto.getRequestId());
        if (request == null) {
            throw new BusinessException("报修工单不存在");
        }
        if (request.getRequestStatus() != 0) {
            throw new BusinessException("仅待审批状态的工单可以修改描述");
        }
        request.setRequestDescription(dto.getRequestDescription());
        request.setRequestUpdateTime(LocalDateTime.now());
        requestService.updateById(request);
        return Result.success();
    }

    @PutMapping("/approve/{id}")
    @RequireRole("ADMIN")
    public Result<Void> approve(@PathVariable String id) {
        Request request = requestService.getById(id);
        if (request == null) {
            throw new BusinessException("报修工单不存在");
        }
        if (request.getRequestStatus() != 0) {
            throw new BusinessException("仅待审批状态的工单可以审批");
        }
        request.setRequestStatus(1);
        request.setRequestUpdateTime(LocalDateTime.now());
        requestService.updateById(request);

        // 审批通过后设备标记为异常
        Equipment equipment = equipmentService.getById(request.getEquipmentId());
        if (equipment != null) {
            equipment.setEquipmentStatus(2);
            equipmentService.updateById(equipment);
        }

        // 自动派单：创建维修记录并通知检修人员
        List<Inspector> inspectors = inspectorService.list();
        if (inspectors != null && !inspectors.isEmpty()) {
            Inspector assigned = inspectors.get(0);
            Maintenance maintenance = new Maintenance();
            maintenance.setMaintenanceId("MTN" + (System.currentTimeMillis() % 10000000));
            maintenance.setRequestId(request.getRequestId());
            maintenance.setEquipmentId(request.getEquipmentId());
            maintenance.setMaintainerId(assigned.getInspectorId());
            maintenance.setMaintenanceResult("系统已派单，待检修人员处理");
            maintenance.setMaintenanceTime(LocalDateTime.now());
            maintenanceService.save(maintenance);
        }

        return Result.success();
    }

    @PutMapping("/reject/{id}")
    @RequireRole("ADMIN")
    public Result<Void> reject(@PathVariable String id) {
        Request request = requestService.getById(id);
        if (request == null) {
            throw new BusinessException("报修工单不存在");
        }
        if (request.getRequestStatus() != 0) {
            throw new BusinessException("仅待审批状态的工单可以退回");
        }
        request.setRequestStatus(2);
        request.setRequestUpdateTime(LocalDateTime.now());
        requestService.updateById(request);
        return Result.success();
    }

    private RequestVO convertToVO(Request request) {
        RequestVO vo = new RequestVO();
        BeanUtils.copyProperties(request, vo);
        return vo;
    }
}
