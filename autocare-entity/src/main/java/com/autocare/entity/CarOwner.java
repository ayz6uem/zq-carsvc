package com.autocare.entity;

import com.autocare.entity.enums.MemberLevel;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("car_owner")
@Schema(description = "车主信息")
public class CarOwner {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "车主ID")
    private Long id;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "身份证号")
    private String idCard;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "会员等级")
    @TableField("member_level")
    private MemberLevel memberLevel;

    @Schema(description = "累计消费金额")
    @TableField("total_spent")
    private BigDecimal totalSpent;

    @Schema(description = "积分")
    private Integer points;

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
