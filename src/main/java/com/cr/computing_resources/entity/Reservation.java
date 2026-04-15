package com.cr.computing_resources.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 算力预约记录表
 * @TableName reservation
 */
@TableName(value ="reservation")
@Data
public class Reservation {
    /**
     * 预约记录唯一编号
     */
    @TableId
    private String reservationId;

    /**
     * 6位随机预约核销码
     */
    private String reservationCode;

    /**
     * 预约生效开始时间
     */
    private LocalDateTime reservationStart;

    /**
     * 预约自动失效时间
     */
    private LocalDateTime reservationEnd;

    /**
     * 有效状态 (1:有效, 0:失效/已核销)
     */
    private Integer reservationValid;

    /**
     * 关联用户账号
     */
    private Integer userId;

    /**
     * 关联设备编号
     */
    private String equipmentId;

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
        Reservation other = (Reservation) that;
        return (this.getReservationId() == null ? other.getReservationId() == null : this.getReservationId().equals(other.getReservationId()))
            && (this.getReservationCode() == null ? other.getReservationCode() == null : this.getReservationCode().equals(other.getReservationCode()))
            && (this.getReservationStart() == null ? other.getReservationStart() == null : this.getReservationStart().equals(other.getReservationStart()))
            && (this.getReservationEnd() == null ? other.getReservationEnd() == null : this.getReservationEnd().equals(other.getReservationEnd()))
            && (this.getReservationValid() == null ? other.getReservationValid() == null : this.getReservationValid().equals(other.getReservationValid()))
            && (this.getUserId() == null ? other.getUserId() == null : this.getUserId().equals(other.getUserId()))
            && (this.getEquipmentId() == null ? other.getEquipmentId() == null : this.getEquipmentId().equals(other.getEquipmentId()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getReservationId() == null) ? 0 : getReservationId().hashCode());
        result = prime * result + ((getReservationCode() == null) ? 0 : getReservationCode().hashCode());
        result = prime * result + ((getReservationStart() == null) ? 0 : getReservationStart().hashCode());
        result = prime * result + ((getReservationEnd() == null) ? 0 : getReservationEnd().hashCode());
        result = prime * result + ((getReservationValid() == null) ? 0 : getReservationValid().hashCode());
        result = prime * result + ((getUserId() == null) ? 0 : getUserId().hashCode());
        result = prime * result + ((getEquipmentId() == null) ? 0 : getEquipmentId().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", reservationId=").append(reservationId);
        sb.append(", reservationCode=").append(reservationCode);
        sb.append(", reservationStart=").append(reservationStart);
        sb.append(", reservationEnd=").append(reservationEnd);
        sb.append(", reservationValid=").append(reservationValid);
        sb.append(", userId=").append(userId);
        sb.append(", equipmentId=").append(equipmentId);
        sb.append("]");
        return sb.toString();
    }
}