package com.cr.computing_resources.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class InspectionVO {

    private String inspectionId;
    private LocalDateTime inspectionTime;
    private String inspectionResult;
    private Integer inspectorId;
    private String equipmentId;
}
