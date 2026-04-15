package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserLoginDTO {

    @NotBlank(message = "手机号不能为空")
    private String userPhone;

    @NotBlank(message = "密码不能为空")
    private String userPassword;
}
