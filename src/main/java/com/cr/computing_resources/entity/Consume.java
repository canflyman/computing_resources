package com.cr.computing_resources.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 算力租赁消费记录表
 * @TableName consume
 */
@TableName(value ="consume")
@Data
public class Consume {
    /**
     * 消费记录编号
     */
    @TableId
    private String consumeId;

    /**
     * 关联的原始预约记录 ID
     */
    private String reservationId;

    /**
     * 资源租赁开始时间
     */
    private LocalDateTime consumeStart;

    /**
     * 资源租赁结束时间
     */
    private LocalDateTime consumeEnd;

    /**
     * 实际结算金额
     */
    private BigDecimal consumeAmount;

    /**
     * 租赁设备编号
     */
    private String equipmentId;

    /**
     * 承租用户账号
     */
    private Integer userId;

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
        Consume other = (Consume) that;
        return (this.getConsumeId() == null ? other.getConsumeId() == null : this.getConsumeId().equals(other.getConsumeId()))
            && (this.getReservationId() == null ? other.getReservationId() == null : this.getReservationId().equals(other.getReservationId()))
            && (this.getConsumeStart() == null ? other.getConsumeStart() == null : this.getConsumeStart().equals(other.getConsumeStart()))
            && (this.getConsumeEnd() == null ? other.getConsumeEnd() == null : this.getConsumeEnd().equals(other.getConsumeEnd()))
            && (this.getConsumeAmount() == null ? other.getConsumeAmount() == null : this.getConsumeAmount().equals(other.getConsumeAmount()))
            && (this.getEquipmentId() == null ? other.getEquipmentId() == null : this.getEquipmentId().equals(other.getEquipmentId()))
            && (this.getUserId() == null ? other.getUserId() == null : this.getUserId().equals(other.getUserId()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getConsumeId() == null) ? 0 : getConsumeId().hashCode());
        result = prime * result + ((getReservationId() == null) ? 0 : getReservationId().hashCode());
        result = prime * result + ((getConsumeStart() == null) ? 0 : getConsumeStart().hashCode());
        result = prime * result + ((getConsumeEnd() == null) ? 0 : getConsumeEnd().hashCode());
        result = prime * result + ((getConsumeAmount() == null) ? 0 : getConsumeAmount().hashCode());
        result = prime * result + ((getEquipmentId() == null) ? 0 : getEquipmentId().hashCode());
        result = prime * result + ((getUserId() == null) ? 0 : getUserId().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", consumeId=").append(consumeId);
        sb.append(", reservationId=").append(reservationId);
        sb.append(", consumeStart=").append(consumeStart);
        sb.append(", consumeEnd=").append(consumeEnd);
        sb.append(", consumeAmount=").append(consumeAmount);
        sb.append(", equipmentId=").append(equipmentId);
        sb.append(", userId=").append(userId);
        sb.append("]");
        return sb.toString();
    }
}