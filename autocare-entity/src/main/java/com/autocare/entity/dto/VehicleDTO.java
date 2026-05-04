package com.autocare.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "车辆DTO")
public class VehicleDTO {

    @Schema(description = "车辆ID（新增时为空）")
    private Long id;

    @NotBlank(message = "车牌号不能为空")
    @Schema(description = "车牌号")
    private String plateNo;

    @NotBlank(message = "品牌不能为空")
    @Schema(description = "品牌")
    private String brand;

    @NotBlank(message = "型号不能为空")
    @Schema(description = "型号")
    private String model;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "车架号")
    private String vin;

    @Schema(description = "发动机号")
    private String engineNo;

    @NotNull(message = "当前里程不能为空")
    @Schema(description = "当前里程")
    private Integer mileage;

    @Schema(description = "购买日期")
    private LocalDate purchaseDate;

    @Schema(description = "保险到期日期")
    private LocalDate insuranceExpiry;

    @Schema(description = "年检到期日期")
    private LocalDate annualInspectionExpiry;
}
