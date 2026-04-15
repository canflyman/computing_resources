package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminUpdateDTO {

    @NotNull(message = "管理员ID不能为空")
    private Integer adminId;

    @NotBlank(message = "管理员姓名不能为空")
    private String adminName;

    @NotBlank(message = "联系电话不能为空")
    private String adminPhone;

    private String adminPassword;
}
