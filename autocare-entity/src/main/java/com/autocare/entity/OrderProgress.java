package com.autocare.entity;

import com.autocare.entity.enums.ProgressStage;
import com.autocare.entity.enums.ProgressStatus;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName(value = "order_progress", autoResultMap = true)
@Schema(description = "工单进度")
public class OrderProgress {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "进度ID")
    private Long id;

    @Schema(description = "工单ID")
    @TableField("order_id")
    private Long orderId;

    @Schema(description = "阶段")
    private ProgressStage stage;

    @Schema(description = "状态")
    private ProgressStatus status;

    @Schema(description = "开始时间")
    @TableField("started_at")
    private LocalDateTime startedAt;

    @Schema(description = "完成时间")
    @TableField("completed_at")
    private LocalDateTime completedAt;

    @Schema(description = "备注")
    private String note;

    @Schema(description = "过程照片（URL数组）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> images;

    @Schema(description = "创建时间")
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
