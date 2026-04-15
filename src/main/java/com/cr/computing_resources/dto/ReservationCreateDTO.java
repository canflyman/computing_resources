package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationCreateDTO {

    @NotBlank(message = "预约记录编号不能为空")
    private String reservationId;

    @NotNull(message = "预约开始时间不能为空")
    private LocalDateTime reservationStart;

    @NotNull(message = "预约结束时间不能为空")
    private LocalDateTime reservationEnd;

    @NotNull(message = "关联用户账号不能为空")
    private Integer userId;

    @NotBlank(message = "关联设备编号不能为空")
    private String equipmentId;
}
