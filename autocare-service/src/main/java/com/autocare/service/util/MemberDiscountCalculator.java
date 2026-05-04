package com.autocare.service.util;

import com.autocare.entity.enums.MemberLevel;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class MemberDiscountCalculator {

    public BigDecimal calculateDiscountAmount(MemberLevel memberLevel, BigDecimal totalAmount) {
        if (memberLevel == null || totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        double discountRate = 1.0 - memberLevel.getDiscount();
        return totalAmount.multiply(BigDecimal.valueOf(discountRate))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateFinalAmount(MemberLevel memberLevel, BigDecimal totalAmount) {
        if (memberLevel == null || totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return totalAmount;
        }

        double discount = memberLevel.getDiscount();
        return totalAmount.multiply(BigDecimal.valueOf(discount))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getDiscountRate(MemberLevel memberLevel) {
        if (memberLevel == null) {
            return BigDecimal.ONE;
        }
        return BigDecimal.valueOf(memberLevel.getDiscount());
    }

    public String getDiscountDescription(MemberLevel memberLevel) {
        if (memberLevel == null) {
            return "无折扣";
        }

        double discountPercent = memberLevel.getDiscount() * 100;
        return String.format("%s (%s折)", memberLevel.getName(),
                (int) discountPercent == discountPercent
                        ? String.format("%.0f", discountPercent)
                        : String.format("%.1f", discountPercent));
    }
}
