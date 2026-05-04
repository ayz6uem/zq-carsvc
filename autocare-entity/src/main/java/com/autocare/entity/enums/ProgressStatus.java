package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "进度状态")
public enum ProgressStatus {

    STARTED("STARTED", "已开始"),
    COMPLETED("COMPLETED", "已完成");

    private final String code;
    private final String name;

    public static ProgressStatus fromCode(String code) {
        for (ProgressStatus status : values()) {
            if (status.getCode().equalsIgnoreCase(code)) {
                return status;
            }
        }
        return STARTED;
    }
}
