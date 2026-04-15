package com.cr.computing_resources.vo;

import lombok.Data;

@Data
public class EquipmentVO {

    private String equipmentId;
    private String equipmentType;
    private String equipmentConfig;
    private Integer equipmentStatus;
    private String equipmentLocation;
    private String equipmentIp;
    private Integer equipmentPort;
}
