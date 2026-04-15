package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RequestSubmitDTO {

    @NotBlank(message = "报修工单编号不能为空")
    private String requestId;

    @NotBlank(message = "故障详细现象描述不能为空")
    private String requestDescription;

    @NotBlank(message = "故障设备编号不能为空")
    private String equipmentId;

    @NotNull(message = "报修发起人ID不能为空")
    private Integer reporterId;

    @NotNull(message = "发起人身份不能为空")
    private Integer reporterType;
}
