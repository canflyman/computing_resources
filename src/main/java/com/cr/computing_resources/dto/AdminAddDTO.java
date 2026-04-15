package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdminAddDTO {

    @NotBlank(message = "密码不能为空")
    private String adminPassword;

    @NotBlank(message = "管理员姓名不能为空")
    private String adminName;

    @NotBlank(message = "联系电话不能为空")
    private String adminPhone;
}
