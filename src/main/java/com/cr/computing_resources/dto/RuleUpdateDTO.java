package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RuleUpdateDTO {

    @NotBlank(message = "计费规则编号不能为空")
    private String ruleId;

    @NotNull(message = "租赁单价不能为空")
    private BigDecimal ruleRate;

    @NotBlank(message = "设备类型不能为空")
    private String equipmentType;
}
