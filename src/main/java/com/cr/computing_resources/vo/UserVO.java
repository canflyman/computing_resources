package com.cr.computing_resources.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class UserVO {

    private Integer userId;
    private String userName;
    private String userPhone;
    private BigDecimal userBalance;
    private Integer userStatus;
    private LocalDateTime userCreateTime;
}
