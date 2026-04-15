package com.cr.computing_resources.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 设备定期检修记录表
 * @TableName inspection
 */
@TableName(value ="inspection")
@Data
public class Inspection {
    /**
     * 巡检归档编号
     */
    @TableId
    private String inspectionId;

    /**
     * 定期巡检执行时间
     */
    private LocalDateTime inspectionTime;

    /**
     * 硬件工况检查结论
     */
    private String inspectionResult;

    /**
     * 执行检修人员 ID
     */
    private Integer inspectorId;

    /**
     * 巡检设备编号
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
        Inspection other = (Inspection) that;
        return (this.getInspectionId() == null ? other.getInspectionId() == null : this.getInspectionId().equals(other.getInspectionId()))
            && (this.getInspectionTime() == null ? other.getInspectionTime() == null : this.getInspectionTime().equals(other.getInspectionTime()))
            && (this.getInspectionResult() == null ? other.getInspectionResult() == null : this.getInspectionResult().equals(other.getInspectionResult()))
            && (this.getInspectorId() == null ? other.getInspectorId() == null : this.getInspectorId().equals(other.getInspectorId()))
            && (this.getEquipmentId() == null ? other.getEquipmentId() == null : this.getEquipmentId().equals(other.getEquipmentId()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getInspectionId() == null) ? 0 : getInspectionId().hashCode());
        result = prime * result + ((getInspectionTime() == null) ? 0 : getInspectionTime().hashCode());
        result = prime * result + ((getInspectionResult() == null) ? 0 : getInspectionResult().hashCode());
        result = prime * result + ((getInspectorId() == null) ? 0 : getInspectorId().hashCode());
        result = prime * result + ((getEquipmentId() == null) ? 0 : getEquipmentId().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", inspectionId=").append(inspectionId);
        sb.append(", inspectionTime=").append(inspectionTime);
        sb.append(", inspectionResult=").append(inspectionResult);
        sb.append(", inspectorId=").append(inspectorId);
        sb.append(", equipmentId=").append(equipmentId);
        sb.append("]");
        return sb.toString();
    }
}