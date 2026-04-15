package com.cr.computing_resources.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationVO {

    private String reservationId;
    private String reservationCode;
    private LocalDateTime reservationStart;
    private LocalDateTime reservationEnd;
    private Integer reservationValid;
    private Integer userId;
    private String equipmentId;
}
