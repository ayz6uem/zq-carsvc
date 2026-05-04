package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "检查项状态")
public enum InspectionItemStatus {

    GOOD("GOOD", "正常", "success"),
    NEEDS_ATTENTION("NEEDS_ATTENTION", "需注意", "warning"),
    REPLACED("REPLACED", "需更换", "danger");

    private final String code;
    private final String name;
    private final String level;

    public static InspectionItemStatus fromCode(String code) {
        for (InspectionItemStatus status : values()) {
            if (status.getCode().equalsIgnoreCase(code)) {
                return status;
            }
        }
        return GOOD;
    }
}
