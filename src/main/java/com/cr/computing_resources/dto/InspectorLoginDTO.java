package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InspectorLoginDTO {

    @NotBlank(message = "检修人员手机号不能为空")
    private String inspectorPhone;

    @NotBlank(message = "密码不能为空")
    private String inspectorPassword;
}
