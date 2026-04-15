package com.cr.computing_resources.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.dto.InspectionAddDTO;
import com.cr.computing_resources.dto.InspectionUpdateDTO;
import com.cr.computing_resources.entity.Equipment;
import com.cr.computing_resources.entity.Inspector;
import com.cr.computing_resources.entity.Inspection;
import com.cr.computing_resources.exception.BusinessException;
import com.cr.computing_resources.service.EquipmentService;
import com.cr.computing_resources.service.InspectionService;
import com.cr.computing_resources.service.InspectorService;
import com.cr.computing_resources.vo.InspectionVO;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inspection")
public class InspectionController {

    private final InspectionService inspectionService;
    private final EquipmentService equipmentService;
    private final InspectorService inspectorService;

    public InspectionController(InspectionService inspectionService,
                                EquipmentService equipmentService,
                                InspectorService inspectorService) {
        this.inspectionService = inspectionService;
        this.equipmentService = equipmentService;
        this.inspectorService = inspectorService;
    }

    @GetMapping("/list")
    @RequireRole("ADMIN")
    public Result<List<InspectionVO>> list() {
        List<Inspection> list = inspectionService.list();
        List<InspectionVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/detail/{id}")
    public Result<InspectionVO> detail(@PathVariable String id) {
        Inspection inspection = inspectionService.getById(id);
        if (inspection == null) {
            throw new BusinessException("巡检记录不存在");
        }
        return Result.success(convertToVO(inspection));
    }

    @GetMapping("/listByEquipment/{equipmentId}")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<List<InspectionVO>> listByEquipment(@PathVariable String equipmentId) {
        List<Inspection> list = inspectionService.list(
                new QueryWrapper<Inspection>().eq("equipment_id", equipmentId)
        );
        List<InspectionVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @GetMapping("/listByInspector/{inspectorId}")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<List<InspectionVO>> listByInspector(@PathVariable Integer inspectorId) {
        List<Inspection> list = inspectionService.list(
                new QueryWrapper<Inspection>().eq("inspector_id", inspectorId)
        );
        List<InspectionVO> vos = list.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(vos);
    }

    @PostMapping("/add")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<Void> add(@Valid @RequestBody InspectionAddDTO dto) {
        Equipment equipment = equipmentService.getById(dto.getEquipmentId());
        if (equipment == null) {
            throw new BusinessException("设备不存在");
        }

        Inspector inspector = inspectorService.getById(dto.getInspectorId());
        if (inspector == null) {
            throw new BusinessException("检修人员不存在");
        }

        Inspection existing = inspectionService.getById(dto.getInspectionId());
        if (existing != null) {
            throw new BusinessException("巡检归档编号已存在");
        }

        Inspection inspection = new Inspection();
        BeanUtils.copyProperties(dto, inspection);
        inspection.setInspectionTime(LocalDateTime.now());
        inspectionService.save(inspection);
        return Result.success();
    }

    @PutMapping("/update")
    @RequireRole({"ADMIN", "INSPECTOR"})
    public Result<Void> update(@Valid @RequestBody InspectionUpdateDTO dto) {
        Inspection inspection = inspectionService.getById(dto.getInspectionId());
        if (inspection == null) {
            throw new BusinessException("巡检记录不存在");
        }
        inspection.setInspectionResult(dto.getInspectionResult());
        inspection.setInspectionTime(LocalDateTime.now());
        inspectionService.updateById(inspection);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    @RequireRole("ADMIN")
    public Result<Void> delete(@PathVariable String id) {
        Inspection inspection = inspectionService.getById(id);
        if (inspection == null) {
            throw new BusinessException("巡检记录不存在");
        }
        inspectionService.removeById(id);
        return Result.success();
    }

    private InspectionVO convertToVO(Inspection inspection) {
        InspectionVO vo = new InspectionVO();
        BeanUtils.copyProperties(inspection, vo);
        return vo;
    }
}
