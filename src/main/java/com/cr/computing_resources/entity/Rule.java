package com.cr.computing_resources.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 算力计费规则表
 * @TableName rule
 */
@TableName(value ="rule")
@Data
public class Rule {
    /**
     * 计费规则唯一编号
     */
    @TableId
    private String ruleId;

    /**
     * 租赁单价 (单位/小时)
     */
    private BigDecimal ruleRate;

    /**
     * 对应的硬件规格类型
     */
    private String equipmentType;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Rule other = (Rule) that;
        return (this.getRuleId() == null ? other.getRuleId() == null : this.getRuleId().equals(other.getRuleId()))
            && (this.getRuleRate() == null ? other.getRuleRate() == null : this.getRuleRate().equals(other.getRuleRate()))
            && (this.getEquipmentType() == null ? other.getEquipmentType() == null : this.getEquipmentType().equals(other.getEquipmentType()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getRuleId() == null) ? 0 : getRuleId().hashCode());
        result = prime * result + ((getRuleRate() == null) ? 0 : getRuleRate().hashCode());
        result = prime * result + ((getEquipmentType() == null) ? 0 : getEquipmentType().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ruleId=").append(ruleId);
        sb.append(", ruleRate=").append(ruleRate);
        sb.append(", equipmentType=").append(equipmentType);
        sb.append("]");
        return sb.toString();
    }
}