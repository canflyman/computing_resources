package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InspectorUpdateDTO {

    @NotNull(message = "检修人员工号不能为空")
    private Integer inspectorId;

    @NotBlank(message = "检修人员姓名不能为空")
    private String inspectorName;

    @NotBlank(message = "联系电话不能为空")
    private String inspectorPhone;

    private String inspectorPassword;
}
