package com.cr.computing_resources.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransactionLogVO {

    private String logId;
    private Integer userId;
    private Integer transType;
    private BigDecimal transAmount;
    private LocalDateTime transTime;
}
