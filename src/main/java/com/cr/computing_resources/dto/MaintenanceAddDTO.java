package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MaintenanceAddDTO {

    @NotBlank(message = "维修归档编号不能为空")
    private String maintenanceId;

    @NotBlank(message = "关联报修单编号不能为空")
    private String requestId;

    @NotBlank(message = "故障处理结果陈述不能为空")
    private String maintenanceResult;

    @NotNull(message = "负责维修人员ID不能为空")
    private Integer maintainerId;

    @NotBlank(message = "维修设备编号不能为空")
    private String equipmentId;
}
