package com.cr.computing_resources.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 异常抢修/维修处理记录表
 * @TableName maintenance
 */
@TableName(value ="maintenance")
@Data
public class Maintenance {
    /**
     * 维修归档编号
     */
    @TableId
    private String maintenanceId;

    /**
     * 关联的报修单编号
     */
    private String requestId;

    /**
     * 故障排除时间
     */
    private LocalDateTime maintenanceTime;

    /**
     * 故障处理结果陈述
     */
    private String maintenanceResult;

    /**
     * 负责维修人员 ID
     */
    private Integer maintainerId;

    /**
     * 维修设备编号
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
        Maintenance other = (Maintenance) that;
        return (this.getMaintenanceId() == null ? other.getMaintenanceId() == null : this.getMaintenanceId().equals(other.getMaintenanceId()))
            && (this.getRequestId() == null ? other.getRequestId() == null : this.getRequestId().equals(other.getRequestId()))
            && (this.getMaintenanceTime() == null ? other.getMaintenanceTime() == null : this.getMaintenanceTime().equals(other.getMaintenanceTime()))
            && (this.getMaintenanceResult() == null ? other.getMaintenanceResult() == null : this.getMaintenanceResult().equals(other.getMaintenanceResult()))
            && (this.getMaintainerId() == null ? other.getMaintainerId() == null : this.getMaintainerId().equals(other.getMaintainerId()))
            && (this.getEquipmentId() == null ? other.getEquipmentId() == null : this.getEquipmentId().equals(other.getEquipmentId()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getMaintenanceId() == null) ? 0 : getMaintenanceId().hashCode());
        result = prime * result + ((getRequestId() == null) ? 0 : getRequestId().hashCode());
        result = prime * result + ((getMaintenanceTime() == null) ? 0 : getMaintenanceTime().hashCode());
        result = prime * result + ((getMaintenanceResult() == null) ? 0 : getMaintenanceResult().hashCode());
        result = prime * result + ((getMaintainerId() == null) ? 0 : getMaintainerId().hashCode());
        result = prime * result + ((getEquipmentId() == null) ? 0 : getEquipmentId().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", maintenanceId=").append(maintenanceId);
        sb.append(", requestId=").append(requestId);
        sb.append(", maintenanceTime=").append(maintenanceTime);
        sb.append(", maintenanceResult=").append(maintenanceResult);
        sb.append(", maintainerId=").append(maintainerId);
        sb.append(", equipmentId=").append(equipmentId);
        sb.append("]");
        return sb.toString();
    }
}