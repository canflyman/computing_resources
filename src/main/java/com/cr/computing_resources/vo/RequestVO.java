package com.cr.computing_resources.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RequestVO {

    private String requestId;
    private LocalDateTime requestCreateTime;
    private LocalDateTime requestUpdateTime;
    private String requestDescription;
    private Integer requestStatus;
    private String equipmentId;
    private Integer reporterId;
    private Integer reporterType;
}
