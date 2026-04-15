package com.cr.computing_resources.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MaintenanceVO {

    private String maintenanceId;
    private String requestId;
    private LocalDateTime maintenanceTime;
    private String maintenanceResult;
    private Integer maintainerId;
    private String equipmentId;
}
