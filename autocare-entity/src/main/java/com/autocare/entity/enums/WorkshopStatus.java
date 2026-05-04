package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "门店状态")
public enum WorkshopStatus {

    OPEN("OPEN", "营业中"),
    CLOSED("CLOSED", "已关闭"),
    MAINTENANCE("MAINTENANCE", "门店维护中");

    private final String code;
    private final String name;

    public static WorkshopStatus fromCode(String code) {
        for (WorkshopStatus status : values()) {
            if (status.getCode().equalsIgnoreCase(code)) {
                return status;
            }
        }
        return CLOSED;
    }

    public boolean isOpen() {
        return this == OPEN;
    }
}
