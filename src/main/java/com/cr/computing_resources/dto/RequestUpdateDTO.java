package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RequestUpdateDTO {

    @NotBlank(message = "报修工单编号不能为空")
    private String requestId;

    @NotBlank(message = "故障详细现象描述不能为空")
    private String requestDescription;
}
