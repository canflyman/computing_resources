package com.cr.computing_resources.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 算力物理设备表
 * @TableName equipment
 */
@TableName(value ="equipment")
@Data
public class Equipment {
    /**
     * 设备资产编号
     */
    @TableId
    private String equipmentId;

    /**
     * 设备类型 (如 GPU/CPU)
     */
    private String equipmentType;

    /**
     * 详细硬件配置参数
     */
    private String equipmentConfig;

    /**
     * 运行状态 (1:正常运行, 0:停止运行, 2:异常)
     */
    private Integer equipmentStatus;

    /**
     * 物理机房位置
     */
    private String equipmentLocation;

    /**
     * 远程连接 IP 地址
     */
    private String equipmentIp;

    /**
     * 远程连接端口号
     */
    private Integer equipmentPort;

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
        Equipment other = (Equipment) that;
        return (this.getEquipmentId() == null ? other.getEquipmentId() == null : this.getEquipmentId().equals(other.getEquipmentId()))
            && (this.getEquipmentType() == null ? other.getEquipmentType() == null : this.getEquipmentType().equals(other.getEquipmentType()))
            && (this.getEquipmentConfig() == null ? other.getEquipmentConfig() == null : this.getEquipmentConfig().equals(other.getEquipmentConfig()))
            && (this.getEquipmentStatus() == null ? other.getEquipmentStatus() == null : this.getEquipmentStatus().equals(other.getEquipmentStatus()))
            && (this.getEquipmentLocation() == null ? other.getEquipmentLocation() == null : this.getEquipmentLocation().equals(other.getEquipmentLocation()))
            && (this.getEquipmentIp() == null ? other.getEquipmentIp() == null : this.getEquipmentIp().equals(other.getEquipmentIp()))
            && (this.getEquipmentPort() == null ? other.getEquipmentPort() == null : this.getEquipmentPort().equals(other.getEquipmentPort()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getEquipmentId() == null) ? 0 : getEquipmentId().hashCode());
        result = prime * result + ((getEquipmentType() == null) ? 0 : getEquipmentType().hashCode());
        result = prime * result + ((getEquipmentConfig() == null) ? 0 : getEquipmentConfig().hashCode());
        result = prime * result + ((getEquipmentStatus() == null) ? 0 : getEquipmentStatus().hashCode());
        result = prime * result + ((getEquipmentLocation() == null) ? 0 : getEquipmentLocation().hashCode());
        result = prime * result + ((getEquipmentIp() == null) ? 0 : getEquipmentIp().hashCode());
        result = prime * result + ((getEquipmentPort() == null) ? 0 : getEquipmentPort().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", equipmentId=").append(equipmentId);
        sb.append(", equipmentType=").append(equipmentType);
        sb.append(", equipmentConfig=").append(equipmentConfig);
        sb.append(", equipmentStatus=").append(equipmentStatus);
        sb.append(", equipmentLocation=").append(equipmentLocation);
        sb.append(", equipmentIp=").append(equipmentIp);
        sb.append(", equipmentPort=").append(equipmentPort);
        sb.append("]");
        return sb.toString();
    }
}