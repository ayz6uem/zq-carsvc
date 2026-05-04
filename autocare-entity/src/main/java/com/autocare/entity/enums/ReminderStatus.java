package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "提醒状态")
public enum ReminderStatus {

    PENDING("PENDING", "待发送"),
    SENT("SENT", "已发送"),
    COMPLETED("COMPLETED", "已完成");

    private final String code;
    private final String name;

    public static ReminderStatus fromCode(String code) {
        for (ReminderStatus status : values()) {
            if (status.getCode().equalsIgnoreCase(code)) {
                return status;
            }
        }
        return PENDING;
    }
}
