package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "工单类型")
public enum OrderType {

    MAINTENANCE("MAINTENANCE", "保养"),
    REPAIR("REPAIR", "维修"),
    INSPECTION("INSPECTION", "年检"),
    WASHING("WASHING", "洗车");

    private final String code;
    private final String name;

    public static OrderType fromCode(String code) {
        for (OrderType type : values()) {
            if (type.getCode().equalsIgnoreCase(code)) {
                return type;
            }
        }
        return MAINTENANCE;
    }
}
