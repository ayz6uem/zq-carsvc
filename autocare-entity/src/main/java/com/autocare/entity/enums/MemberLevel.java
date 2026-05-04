package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "会员等级")
public enum MemberLevel {

    BRONZE("BRONZE", "青铜会员", 1.0),
    SILVER("SILVER", "白银会员", 0.95),
    GOLD("GOLD", "黄金会员", 0.9),
    PLATINUM("PLATINUM", "铂金会员", 0.85);

    private final String code;
    private final String name;
    private final double discount;

    public static MemberLevel fromCode(String code) {
        for (MemberLevel level : values()) {
            if (level.getCode().equalsIgnoreCase(code)) {
                return level;
            }
        }
        return BRONZE;
    }

    public double calculateDiscountAmount(double amount) {
        return amount * (1 - discount);
    }

    public double calculateFinalAmount(double amount) {
        return amount * discount;
    }
}
