package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "工单进度阶段")
public enum ProgressStage {

    RECEPTION("RECEPTION", "接待", 1),
    DIAGNOSIS("DIAGNOSIS", "诊断", 2),
    REPAIR("REPAIR", "维修", 3),
    QC("QC", "质检", 4),
    DELIVERY("DELIVERY", "交车", 5);

    private final String code;
    private final String name;
    private final int order;

    public static ProgressStage fromCode(String code) {
        for (ProgressStage stage : values()) {
            if (stage.getCode().equalsIgnoreCase(code)) {
                return stage;
            }
        }
        return RECEPTION;
    }

    public ProgressStage next() {
        if (this == DELIVERY) {
            return null;
        }
        return values()[this.ordinal() + 1];
    }

    public ProgressStage previous() {
        if (this == RECEPTION) {
            return null;
        }
        return values()[this.ordinal() - 1];
    }
}
