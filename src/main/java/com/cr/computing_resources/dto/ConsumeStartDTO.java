package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ConsumeStartDTO {

    @NotBlank(message = "消费记录编号不能为空")
    private String consumeId;

    @NotBlank(message = "关联预约记录ID不能为空")
    private String reservationId;

    @NotBlank(message = "租赁设备编号不能为空")
    private String equipmentId;

    @NotNull(message = "承租用户账号不能为空")
    private Integer userId;
}
