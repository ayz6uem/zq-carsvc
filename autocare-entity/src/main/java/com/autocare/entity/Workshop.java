package com.autocare.entity;

import com.autocare.entity.enums.WorkshopStatus;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("workshop")
@Schema(description = "门店信息")
public class Workshop {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "门店ID")
    private Long id;

    @Schema(description = "门店代码（用于生成工单编号）")
    private String code;

    @Schema(description = "门店名称")
    private String name;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "工位数")
    @TableField("work_bays")
    private Integer workBays;

    @Schema(description = "营业时间（JSON格式）")
    @TableField("business_hours")
    private String businessHours;

    @Schema(description = "状态")
    private WorkshopStatus status;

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
