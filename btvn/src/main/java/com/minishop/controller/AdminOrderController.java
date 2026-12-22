package com.minishop.controller;

import com.minishop.entity.OrderStatus;
import com.minishop.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminOrderController {

    private final OrderService orderService;

    public AdminOrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public String adminRoot() {
        return "redirect:/admin/dashboard";
    }

    /**
     * Dashboard tổng quan doanh thu (OBJ-001) & trạng thái đơn hàng.
     */
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("summary", orderService.getRevenueSummary());
        model.addAttribute("recentOrders", orderService.findAll(null).stream().limit(8).toList());
        return "admin/dashboard";
    }

    /**
     * FR-005: Quản lý danh sách đơn hàng (STAFF & OWNER).
     */
    @GetMapping("/orders")
    public String orders(@RequestParam(value = "status", required = false) String statusParam, Model model) {
        OrderStatus filter = null;
        if (statusParam != null && !statusParam.isBlank()) {
            try {
                filter = OrderStatus.valueOf(statusParam.trim());
            } catch (IllegalArgumentException ignored) {
                filter = null;
            }
        }
        model.addAttribute("orders", orderService.findAll(filter));
        model.addAttribute("selectedStatus", filter != null ? filter.name() : "");
        model.addAttribute("statuses", OrderStatus.values());
        return "admin/orders";
    }

    /**
     * FR-005 & RULE-004: Cập nhật trạng thái đơn một chiều Pending -> Shipping -> Done.
     */
    @PostMapping("/orders/{orderId}/status")
    public String updateStatus(@PathVariable String orderId,
                               @RequestParam OrderStatus status,
                               @RequestParam(value = "filter", required = false) String filter,
                               RedirectAttributes redirectAttributes) {
        try {
            orderService.updateOrderStatus(orderId, status);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã cập nhật đơn " + orderId + " sang trạng thái \"" + status.getLabel() + "\".");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        if (filter != null && !filter.isBlank()) {
            return "redirect:/admin/orders?status=" + filter;
        }
        return "redirect:/admin/orders";
    }
}
