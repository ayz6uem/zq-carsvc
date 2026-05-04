package com.autocare.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "工单评价DTO")
public class OrderRateDTO {

    @NotNull(message = "评分不能为空")
    @Min(value = 1, message = "评分范围1-5星")
    @Max(value = 5, message = "评分范围1-5星")
    @Schema(description = "评分（1-5星）")
    private Integer rating;

    @Schema(description = "评价内容")
    private String review;
}
