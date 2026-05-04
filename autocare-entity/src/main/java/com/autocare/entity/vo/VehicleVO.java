package com.autocare.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "车辆VO")
public class VehicleVO {

    @Schema(description = "车辆ID")
    private Long id;

    @Schema(description = "车牌号")
    private String plateNo;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "车架号")
    private String vin;

    @Schema(description = "发动机号")
    private String engineNo;

    @Schema(description = "当前里程")
    private Integer mileage;

    @Schema(description = "购买日期")
    private LocalDate purchaseDate;

    @Schema(description = "保险到期日期")
    private LocalDate insuranceExpiry;

    @Schema(description = "年检到期日期")
    private LocalDate annualInspectionExpiry;

    @Schema(description = "上次保养日期")
    private LocalDate lastServiceDate;

    @Schema(description = "上次保养里程")
    private Integer lastServiceMileage;

    @Schema(description = "是否需要保养提醒")
    private Boolean needsMaintenance;
}
