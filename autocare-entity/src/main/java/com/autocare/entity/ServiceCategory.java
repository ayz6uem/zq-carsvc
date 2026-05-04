package com.autocare.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("service_category")
@Schema(description = "服务类目")
public class ServiceCategory {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "类目ID")
    private Long id;

    @Schema(description = "类目名称")
    private String name;

    @Schema(description = "父类目ID")
    @TableField("parent_id")
    private Long parentId;

    @Schema(description = "图标")
    private String icon;

    @Schema(description = "预计时长（分钟）")
    @TableField("estimated_duration")
    private Integer estimatedDuration;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "是否定期保养项")
    @TableField("is_regular_maintenance")
    private Integer isRegularMaintenance;

    @Schema(description = "排序")
    private Integer sort;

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
