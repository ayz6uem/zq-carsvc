package com.autocare.entity;

import com.autocare.entity.enums.ReminderStatus;
import com.autocare.entity.enums.ReminderType;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("maintenance_reminder")
@Schema(description = "保养提醒")
public class MaintenanceReminder {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "提醒ID")
    private Long id;

    @Schema(description = "车辆ID")
    @TableField("vehicle_id")
    private Long vehicleId;

    @Schema(description = "提醒类型")
    private ReminderType type;

    @Schema(description = "触发值（里程数或天数）")
    @TableField("trigger_value")
    private Integer triggerValue;

    @Schema(description = "提醒消息")
    @TableField("reminder_message")
    private String reminderMessage;

    @Schema(description = "状态")
    private ReminderStatus status;

    @Schema(description = "到期日期")
    @TableField("due_date")
    private LocalDate dueDate;

    @Schema(description = "发送时间")
    @TableField("sent_at")
    private LocalDateTime sentAt;

    @Schema(description = "完成时间")
    @TableField("completed_at")
    private LocalDateTime completedAt;

    @Schema(description = "创建时间")
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    @TableField(value = "updated_at", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
