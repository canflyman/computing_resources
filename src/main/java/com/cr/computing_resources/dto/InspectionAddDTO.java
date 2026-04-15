package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InspectionAddDTO {

    @NotBlank(message = "巡检归档编号不能为空")
    private String inspectionId;

    @NotBlank(message = "硬件工况检查结论不能为空")
    private String inspectionResult;

    @NotNull(message = "执行检修人员ID不能为空")
    private Integer inspectorId;

    @NotBlank(message = "巡检设备编号不能为空")
    private String equipmentId;
}
