package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "保养提醒类型")
public enum ReminderType {

    MILEAGE("MILEAGE", "里程提醒"),
    TIME_BASED("TIME_BASED", "时间提醒");

    private final String code;
    private final String name;

    public static ReminderType fromCode(String code) {
        for (ReminderType type : values()) {
            if (type.getCode().equalsIgnoreCase(code)) {
                return type;
            }
        }
        return MILEAGE;
    }
}
