package com.autocare.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("vehicle")
@Schema(description = "车辆信息")
public class Vehicle {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "车辆ID")
    private Long id;

    @Schema(description = "车主ID")
    @TableField("owner_id")
    private Long ownerId;

    @Schema(description = "车牌号")
    @TableField("plate_no")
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
    @TableField("engine_no")
    private String engineNo;

    @Schema(description = "当前里程")
    private Integer mileage;

    @Schema(description = "购买日期")
    @TableField("purchase_date")
    private LocalDate purchaseDate;

    @Schema(description = "保险到期日期")
    @TableField("insurance_expiry")
    private LocalDate insuranceExpiry;

    @Schema(description = "年检到期日期")
    @TableField("annual_inspection_expiry")
    private LocalDate annualInspectionExpiry;

    @Schema(description = "上次保养日期")
    @TableField("last_service_date")
    private LocalDate lastServiceDate;

    @Schema(description = "上次保养里程")
    @TableField("last_service_mileage")
    private Integer lastServiceMileage;

    @Schema(description = "创建时间")
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    @TableLogic
    @TableField("is_deleted")
    private Integer isDeleted;
}
