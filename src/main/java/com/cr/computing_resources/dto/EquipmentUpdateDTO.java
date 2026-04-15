package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EquipmentUpdateDTO {

    @NotBlank(message = "设备资产编号不能为空")
    private String equipmentId;

    @NotBlank(message = "设备类型不能为空")
    private String equipmentType;

    @NotBlank(message = "详细硬件配置参数不能为空")
    private String equipmentConfig;

    @NotNull(message = "运行状态不能为空")
    private Integer equipmentStatus;

    @NotBlank(message = "物理机房位置不能为空")
    private String equipmentLocation;

    private String equipmentIp;

    private Integer equipmentPort;
}
