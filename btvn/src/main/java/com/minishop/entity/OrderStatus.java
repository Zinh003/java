package com.minishop.entity;

public enum OrderStatus {
    Pending("Chờ xử lý", "badge-pending"),
    Shipping("Đang giao", "badge-shipping"),
    Done("Hoàn thành", "badge-done"),
    Cancelled("Đã hủy", "badge-cancelled");

    private final String label;
    private final String badgeClass;

    OrderStatus(String label, String badgeClass) {
        this.label = label;
        this.badgeClass = badgeClass;
    }

    public String getLabel() {
        return label;
    }

    public String getBadgeClass() {
        return badgeClass;
    }

    public OrderStatus getNextStatus() {
        return switch (this) {
            case Pending -> Shipping;
            case Shipping -> Done;
            default -> null;
        };
    }

    public boolean canTransitionTo(OrderStatus target) {
        if (target == null) {
            return false;
        }
        return (this == Pending && target == Shipping)
                || (this == Shipping && target == Done);
    }
}
