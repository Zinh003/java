package com.fpt.minishop.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fpt.minishop.entities.OrderEntity;

@RestController
public class OrderController {

    private List<OrderEntity> getSampleOrders() {
        List<OrderEntity> orders = new ArrayList<>();
        orders.add(new OrderEntity("1", "Dac Nhan Tam", 2));
        orders.add(new OrderEntity("2", "Nha Gia Kim", 1));
        orders.add(new OrderEntity("3", "Dac Nhan Tam", 5));
        orders.add(new OrderEntity("4", "De Men Phieu Luu Ky", 3));
        return orders;
    }

    // 1. Lấy tất cả đơn hàng sách: http://localhost:8080/orders
    @GetMapping("/orders")
    public List<OrderEntity> getOrders() {
        return getSampleOrders();
    }

    // 2. Lấy đơn hàng theo ID: http://localhost:8080/orders/2
    @GetMapping("/orders/{orderId}")
    public List<OrderEntity> getOrderById(@PathVariable String orderId) {
        List<OrderEntity> result = new ArrayList<>();
        for (OrderEntity order : getSampleOrders()) {
            if (order.getOrderId().equals(orderId)) {
                result.add(order);
            }
        }
        return result;
    }

    // 3. Lấy danh sách đơn hàng theo tên sách:
    // Test: http://localhost:8080/orders/search?productName=Dac Nhan Tam
    @GetMapping("/orders/search")
    public List<OrderEntity> getOrdersByProductName(@RequestParam String productName) {
        List<OrderEntity> result = new ArrayList<>();
        for (OrderEntity order : getSampleOrders()) {
            if (order.getProductName().equalsIgnoreCase(productName)) {
                result.add(order);
            }
        }
        return result;
    }

    // 4. Lọc đơn hàng theo số lượng sách tối thiểu:
    // Test: http://localhost:8080/orders/quantity/3
    @GetMapping("/orders/quantity/{minQuantity}")
    public List<OrderEntity> getOrdersByMinQuantity(@PathVariable int minQuantity) {
        List<OrderEntity> result = new ArrayList<>();
        for (OrderEntity order : getSampleOrders()) {
            if (order.getQuantity() >= minQuantity) {
                result.add(order);
            }
        }
        return result;
    }
}