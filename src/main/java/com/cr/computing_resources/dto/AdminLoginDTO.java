package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdminLoginDTO {

    @NotBlank(message = "管理员手机号不能为空")
    private String adminPhone;

    @NotBlank(message = "密码不能为空")
    private String adminPassword;
}
