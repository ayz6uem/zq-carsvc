package com.autocare.entity.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

@Getter
@AllArgsConstructor
@Schema(description = "工单状态")
public enum OrderStatus {

    PENDING("PENDING", "待确认", 1, null, Arrays.asList(CONFIRMED, CANCELLED)),
    CONFIRMED("CONFIRMED", "已确认", 2, Arrays.asList(PENDING), Arrays.asList(DIAGNOSING, CANCELLED)),
    DIAGNOSING("DIAGNOSING", "诊断中", 3, Arrays.asList(CONFIRMED), Arrays.asList(IN_PROGRESS, CANCELLED)),
    IN_PROGRESS("IN_PROGRESS", "维修中", 4, Arrays.asList(DIAGNOSING), Arrays.asList(QUALITY_CHECK)),
    QUALITY_CHECK("QUALITY_CHECK", "质检中", 5, Arrays.asList(IN_PROGRESS), Arrays.asList(COMPLETED)),
    COMPLETED("COMPLETED", "已完成", 6, Arrays.asList(QUALITY_CHECK), Arrays.asList(DELIVERED)),
    DELIVERED("DELIVERED", "已交车", 7, Arrays.asList(COMPLETED), null),
    CANCELLED("CANCELLED", "已取消", 0, Arrays.asList(PENDING, CONFIRMED, DIAGNOSING), null);

    private final String code;
    private final String name;
    private final int order;
    private final List<OrderStatus> allowedPrevious;
    private final List<OrderStatus> allowedNext;

    public static OrderStatus fromCode(String code) {
        for (OrderStatus status : values()) {
            if (status.getCode().equalsIgnoreCase(code)) {
                return status;
            }
        }
        return PENDING;
    }

    public boolean canTransitionTo(OrderStatus nextStatus) {
        if (nextStatus == null) {
            return false;
        }
        if (allowedNext == null) {
            return false;
        }
        return allowedNext.contains(nextStatus);
    }

    public boolean isTerminal() {
        return this == DELIVERED || this == CANCELLED;
    }

    public boolean isInProgress() {
        return this == DIAGNOSING || this == IN_PROGRESS || this == QUALITY_CHECK;
    }
}
