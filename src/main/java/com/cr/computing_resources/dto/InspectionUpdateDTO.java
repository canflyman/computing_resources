package com.cr.computing_resources.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InspectionUpdateDTO {

    @NotBlank(message = "巡检归档编号不能为空")
    private String inspectionId;

    @NotBlank(message = "硬件工况检查结论不能为空")
    private String inspectionResult;
}
