package com.autocare.entity;

import com.autocare.entity.enums.OrderStatus;
import com.autocare.entity.enums.OrderType;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName(value = "service_order", autoResultMap = true)
@Schema(description = "工单信息")
public class ServiceOrder {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "工单ID")
    private Long id;

    @Schema(description = "工单编号")
    @TableField("order_no")
    private String orderNo;

    @Schema(description = "车辆ID")
    @TableField("vehicle_id")
    private Long vehicleId;

    @Schema(description = "门店ID")
    @TableField("workshop_id")
    private Long workshopId;

    @Schema(description = "工单类型")
    private OrderType type;

    @Schema(description = "到店时间")
    @TableField("arrival_time")
    private LocalDateTime arrivalTime;

    @Schema(description = "预计完成时间")
    @TableField("estimated_completion")
    private LocalDateTime estimatedCompletion;

    @Schema(description = "实际完成时间")
    @TableField("actual_completion")
    private LocalDateTime actualCompletion;

    @Schema(description = "保养时里程")
    @TableField("mileage_at_service")
    private Integer mileageAtService;

    @Schema(description = "服务项目（JSON：[{id, name, price, quantity}]）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<OrderItem> items;

    @Schema(description = "使用配件（JSON：[{id, name, price, quantity}]）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<OrderPart> partsUsed;

    @Schema(description = "总金额")
    @TableField("total_amount")
    private BigDecimal totalAmount;

    @Schema(description = "折扣金额")
    @TableField("discount_amount")
    private BigDecimal discountAmount;

    @Schema(description = "实付金额")
    @TableField("final_amount")
    private BigDecimal finalAmount;

    @Schema(description = "工单状态")
    private OrderStatus status;

    @Schema(description = "技师ID")
    @TableField("technician_id")
    private Long technicianId;

    @Schema(description = "服务顾问ID")
    @TableField("advisor_id")
    private Long advisorId;

    @Schema(description = "客户描述")
    @TableField("customer_complaint")
    private String customerComplaint;

    @Schema(description = "技师诊断")
    @TableField("technician_diagnosis")
    private String technicianDiagnosis;

    @Schema(description = "是否需要车主确认额外报价")
    @TableField("needs_owner_confirmation")
    private Integer needsOwnerConfirmation;

    @Schema(description = "额外报价车主确认状态：0待确认，1已确认，2已拒绝")
    @TableField("owner_confirmation_status")
    private Integer ownerConfirmationStatus;

    @Schema(description = "是否已评价")
    @TableField("is_rated")
    private Integer isRated;

    @Schema(description = "评分（1-5星）")
    private Integer rating;

    @Schema(description = "评价内容")
    private String review;

    @Schema(description = "评价时间")
    @TableField("rated_at")
    private LocalDateTime ratedAt;

    @Schema(description = "创建时间")
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    @TableLogic
    @TableField("is_deleted")
    private Integer isDeleted;

    @Data
    public static class OrderItem {
        private Long itemId;
        private String name;
        private BigDecimal price;
        private Integer quantity;
        private String description;
    }

    @Data
    public static class OrderPart {
        private Long partId;
        private String name;
        private String partNo;
        private BigDecimal price;
        private Integer quantity;
    }
}
