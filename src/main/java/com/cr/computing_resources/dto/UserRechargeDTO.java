package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserRechargeDTO {

    @NotNull(message = "用户ID不能为空")
    private Integer userId;

    @NotNull(message = "充值金额不能为空")
    private BigDecimal amount;
}
