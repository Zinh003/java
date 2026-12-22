package com.minishop.controller;

import com.minishop.entity.Order;
import com.minishop.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderTrackingController {

    private final OrderService orderService;

    public OrderTrackingController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * FR-005: Tra cứu trạng thái đơn hàng bằng mã đơn hàng hoặc số điện thoại.
     */
    @GetMapping("/track")
    public String track(@RequestParam(value = "q", required = false) String query, Model model) {
        String trimmed = query != null ? query.trim() : "";
        List<Order> results = List.of();
        boolean searched = !trimmed.isEmpty();
        if (searched) {
            results = orderService.trackOrders(trimmed);
        }
        model.addAttribute("query", trimmed);
        model.addAttribute("searched", searched);
        model.addAttribute("orders", results);
        return "order-tracking";
    }

    /**
     * FR-008 & RULE-001: Khách hàng hủy đơn hàng trong vòng 2 giờ (120 phút) sau khi đặt.
     */
    @PostMapping("/{orderId}/cancel")
    public String cancelOrder(@PathVariable String orderId,
                              @RequestParam(value = "q", required = false) String query,
                              RedirectAttributes redirectAttributes) {
        try {
            orderService.cancelOrderByCustomer(orderId);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã hủy đơn hàng " + orderId + " thành công.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        String redirectQuery = (query != null && !query.isBlank()) ? query.trim() : orderId;
        return "redirect:/orders/track?q=" + redirectQuery;
    }
}
