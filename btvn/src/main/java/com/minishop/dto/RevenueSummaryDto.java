package com.minishop.dto;

import java.math.BigDecimal;

public class RevenueSummaryDto {

    private final BigDecimal totalRevenue;
    private final BigDecimal monthlyTarget;
    private final long pendingCount;
    private final long shippingCount;
    private final long doneCount;
    private final long cancelledCount;
    private final long totalOrders;
    private final long totalProducts;

    public RevenueSummaryDto(BigDecimal totalRevenue,
                             BigDecimal monthlyTarget,
                             long pendingCount,
                             long shippingCount,
                             long doneCount,
                             long cancelledCount,
                             long totalProducts) {
        this.totalRevenue = totalRevenue != null ? totalRevenue : BigDecimal.ZERO;
        this.monthlyTarget = monthlyTarget != null ? monthlyTarget : BigDecimal.valueOf(100_000_000L);
        this.pendingCount = pendingCount;
        this.shippingCount = shippingCount;
        this.doneCount = doneCount;
        this.cancelledCount = cancelledCount;
        this.totalOrders = pendingCount + shippingCount + doneCount + cancelledCount;
        this.totalProducts = totalProducts;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public BigDecimal getMonthlyTarget() {
        return monthlyTarget;
    }

    public int getTargetPercent() {
        if (monthlyTarget.compareTo(BigDecimal.ZERO) <= 0) {
            return 0;
        }
        long pct = totalRevenue.multiply(BigDecimal.valueOf(100))
                .divide(monthlyTarget, java.math.RoundingMode.FLOOR)
                .longValue();
        return (int) Math.min(100, Math.max(0, pct));
    }

    public long getPendingCount() {
        return pendingCount;
    }

    public long getShippingCount() {
        return shippingCount;
    }

    public long getDoneCount() {
        return doneCount;
    }

    public long getCancelledCount() {
        return cancelledCount;
    }

    public long getTotalOrders() {
        return totalOrders;
    }

    public long getTotalProducts() {
        return totalProducts;
    }
}
