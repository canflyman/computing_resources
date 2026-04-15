package com.cr.computing_resources.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ConsumeVO {

    private String consumeId;
    private String reservationId;
    private LocalDateTime consumeStart;
    private LocalDateTime consumeEnd;
    private BigDecimal consumeAmount;
    private String equipmentId;
    private Integer userId;

    private BigDecimal currentAmount;
    private String sshCommand;
    private String sshPassword;
}
