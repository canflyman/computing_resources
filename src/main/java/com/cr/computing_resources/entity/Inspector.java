package com.cr.computing_resources.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 检修人员表
 * @TableName inspector
 */
@TableName(value ="inspector")
@Data
public class Inspector {
    /**
     * 检修人员工号
     */
    @TableId(type = IdType.AUTO)
    private Integer inspectorId;

    /**
     * 登录加密密码
     */
    private String inspectorPassword;

    /**
     * 检修人员姓名
     */
    private String inspectorName;

    /**
     * 检修人员联系电话
     */
    private String inspectorPhone;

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
        Inspector other = (Inspector) that;
        return (this.getInspectorId() == null ? other.getInspectorId() == null : this.getInspectorId().equals(other.getInspectorId()))
            && (this.getInspectorPassword() == null ? other.getInspectorPassword() == null : this.getInspectorPassword().equals(other.getInspectorPassword()))
            && (this.getInspectorName() == null ? other.getInspectorName() == null : this.getInspectorName().equals(other.getInspectorName()))
            && (this.getInspectorPhone() == null ? other.getInspectorPhone() == null : this.getInspectorPhone().equals(other.getInspectorPhone()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getInspectorId() == null) ? 0 : getInspectorId().hashCode());
        result = prime * result + ((getInspectorPassword() == null) ? 0 : getInspectorPassword().hashCode());
        result = prime * result + ((getInspectorName() == null) ? 0 : getInspectorName().hashCode());
        result = prime * result + ((getInspectorPhone() == null) ? 0 : getInspectorPhone().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", inspectorId=").append(inspectorId);
        sb.append(", inspectorPassword=").append(inspectorPassword);
        sb.append(", inspectorName=").append(inspectorName);
        sb.append(", inspectorPhone=").append(inspectorPhone);
        sb.append("]");
        return sb.toString();
    }
}