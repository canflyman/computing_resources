package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MaintenanceUpdateDTO {

    @NotBlank(message = "维修归档编号不能为空")
    private String maintenanceId;

    @NotBlank(message = "故障处理结果陈述不能为空")
    private String maintenanceResult;
}
