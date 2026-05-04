package com.autocare.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName(value = "vehicle_inspection", autoResultMap = true)
@Schema(description = "车辆检查单")
public class VehicleInspection {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "检查单ID")
    private Long id;

    @Schema(description = "工单ID")
    @TableField("order_id")
    private Long orderId;

    @Schema(description = "车辆ID")
    @TableField("vehicle_id")
    private Long vehicleId;

    @Schema(description = "检查项目（JSON数组）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<InspectionItem> items;

    @Schema(description = "整体状况描述")
    @TableField("overall_condition")
    private String overallCondition;

    @Schema(description = "建议维修项（JSON数组）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Recommendation> recommendations;

    @Schema(description = "检查时间")
    @TableField("inspected_at")
    private LocalDateTime inspectedAt;

    @Schema(description = "检查人ID")
    @TableField("inspector_id")
    private Long inspectorId;

    @Schema(description = "创建时间")
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    @Data
    public static class InspectionItem {
        private String category;
        private String name;
        private String status;
        private String description;
        private String imageUrl;
    }

    @Data
    public static class Recommendation {
        private String itemName;
        private String urgency;
        private String description;
        private BigDecimal estimatedPrice;
    }
}
