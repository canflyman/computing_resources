package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserUpdateDTO {

    @NotNull(message = "用户ID不能为空")
    private Integer userId;

    @NotBlank(message = "用户名称不能为空")
    private String userName;

    @NotBlank(message = "联系电话不能为空")
    private String userPhone;

    private String userPassword;
}
