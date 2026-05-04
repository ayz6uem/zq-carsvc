package com.autocare.entity;

import com.autocare.entity.enums.ServiceUnit;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName(value = "service_item", autoResultMap = true)
@Schema(description = "服务项目")
public class ServiceItem {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "服务项目ID")
    private Long id;

    @Schema(description = "类目ID")
    @TableField("category_id")
    private Long categoryId;

    @Schema(description = "项目名称")
    private String name;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "基础价格")
    @TableField("base_price")
    private BigDecimal basePrice;

    @Schema(description = "计价单位")
    private ServiceUnit unit;

    @Schema(description = "预计时长（分钟）")
    @TableField("estimated_minutes")
    private Integer estimatedMinutes;

    @Schema(description = "适用品牌（JSON数组，空为全部适用）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> applicableBrands;

    @Schema(description = "是否启用")
    @TableField("is_enabled")
    private Integer isEnabled;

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
