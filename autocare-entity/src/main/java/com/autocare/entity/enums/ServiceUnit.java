package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "服务单位")
public enum ServiceUnit {

    PER_ITEM("PER_ITEM", "每项"),
    HOUR("HOUR", "每小时"),
    SET("SET", "每套");

    private final String code;
    private final String name;

    public static ServiceUnit fromCode(String code) {
        for (ServiceUnit unit : values()) {
            if (unit.getCode().equalsIgnoreCase(code)) {
                return unit;
            }
        }
        return PER_ITEM;
    }
}
