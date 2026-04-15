package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InspectorAddDTO {

    @NotBlank(message = "密码不能为空")
    private String inspectorPassword;

    @NotBlank(message = "检修人员姓名不能为空")
    private String inspectorName;

    @NotBlank(message = "联系电话不能为空")
    private String inspectorPhone;
}
