package com.cr.computing_resources.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RuleVO {

    private String ruleId;
    private BigDecimal ruleRate;
    private String equipmentType;
}
