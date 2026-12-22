package com.minishop.controller.api;

import com.minishop.entity.Order;
import com.minishop.entity.OrderStatus;
import com.minishop.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API quản lý đơn hàng — bảo vệ bởi ROLE_OWNER / ROLE_STAFF (NFR-002: HTTP 403 Forbidden nếu không đủ quyền).
 */
@RestController
@RequestMapping("/api/admin/orders")
public class AdminOrderApiController {

    private final OrderService orderService;

    public AdminOrderApiController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> list(@RequestParam(required = false) OrderStatus status) {
        return orderService.findAll(status);
    }

    @PatchMapping("/{orderId}/status")
    public ResponseEntity<?> updateStatus(@PathVariable String orderId, @RequestBody Map<String, String> body) {
        String statusStr = body.get("status");
        if (statusStr == null || statusStr.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Thiếu trường status."));
        }
        try {
            OrderStatus target = OrderStatus.valueOf(statusStr.trim());
            Order updated = orderService.updateOrderStatus(orderId, target);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}
