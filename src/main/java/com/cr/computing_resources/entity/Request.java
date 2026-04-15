package com.cr.computing_resources.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 设备故障报修工单表
 * @TableName request
 */
@TableName(value ="request")
@Data
public class Request {
    /**
     * 报修工单编号
     */
    @TableId
    private String requestId;

    /**
     * 工单提交时间
     */
    private LocalDateTime requestCreateTime;

    /**
     * 报修状态更新时间
     */
    private LocalDateTime requestUpdateTime;

    /**
     * 故障详细现象描述
     */
    private String requestDescription;

    /**
     * 受理状态 (0:待审批, 1:审批通过, 2:退回重申)
     */
    private Integer requestStatus;

    /**
     * 故障设备编号
     */
    private String equipmentId;

    /**
     * 报修发起人 ID
     */
    private Integer reporterId;

    /**
     * 发起人身份 (1:用户, 2:管理员)
     */
    private Integer reporterType;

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
        Request other = (Request) that;
        return (this.getRequestId() == null ? other.getRequestId() == null : this.getRequestId().equals(other.getRequestId()))
            && (this.getRequestCreateTime() == null ? other.getRequestCreateTime() == null : this.getRequestCreateTime().equals(other.getRequestCreateTime()))
            && (this.getRequestUpdateTime() == null ? other.getRequestUpdateTime() == null : this.getRequestUpdateTime().equals(other.getRequestUpdateTime()))
            && (this.getRequestDescription() == null ? other.getRequestDescription() == null : this.getRequestDescription().equals(other.getRequestDescription()))
            && (this.getRequestStatus() == null ? other.getRequestStatus() == null : this.getRequestStatus().equals(other.getRequestStatus()))
            && (this.getEquipmentId() == null ? other.getEquipmentId() == null : this.getEquipmentId().equals(other.getEquipmentId()))
            && (this.getReporterId() == null ? other.getReporterId() == null : this.getReporterId().equals(other.getReporterId()))
            && (this.getReporterType() == null ? other.getReporterType() == null : this.getReporterType().equals(other.getReporterType()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getRequestId() == null) ? 0 : getRequestId().hashCode());
        result = prime * result + ((getRequestCreateTime() == null) ? 0 : getRequestCreateTime().hashCode());
        result = prime * result + ((getRequestUpdateTime() == null) ? 0 : getRequestUpdateTime().hashCode());
        result = prime * result + ((getRequestDescription() == null) ? 0 : getRequestDescription().hashCode());
        result = prime * result + ((getRequestStatus() == null) ? 0 : getRequestStatus().hashCode());
        result = prime * result + ((getEquipmentId() == null) ? 0 : getEquipmentId().hashCode());
        result = prime * result + ((getReporterId() == null) ? 0 : getReporterId().hashCode());
        result = prime * result + ((getReporterType() == null) ? 0 : getReporterType().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", requestId=").append(requestId);
        sb.append(", requestCreateTime=").append(requestCreateTime);
        sb.append(", requestUpdateTime=").append(requestUpdateTime);
        sb.append(", requestDescription=").append(requestDescription);
        sb.append(", requestStatus=").append(requestStatus);
        sb.append(", equipmentId=").append(equipmentId);
        sb.append(", reporterId=").append(reporterId);
        sb.append(", reporterType=").append(reporterType);
        sb.append("]");
        return sb.toString();
    }
}