package com.minishop.service;

import com.minishop.dto.CartItemDto;
import com.minishop.dto.CheckoutForm;
import com.minishop.dto.RevenueSummaryDto;
import com.minishop.entity.Order;
import com.minishop.entity.OrderItem;
import com.minishop.entity.OrderStatus;
import com.minishop.entity.Product;
import com.minishop.repository.OrderRepository;
import com.minishop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final BigDecimal monthlyTarget;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        @Value("${minishop.monthly-target-vnd:100000000}") BigDecimal monthlyTarget) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.monthlyTarget = monthlyTarget;
    }

    /**
     * Sinh mã đơn hàng duy nhất tối đa 10 ký tự theo định dạng ORD00001 (SRS mục 5.2).
     */
    private String generateOrderId() {
        long nextSeq = orderRepository.count() + 1;
        String candidate;
        do {
            candidate = String.format("ORD%05d", nextSeq);
            nextSeq++;
        } while (orderRepository.existsById(candidate));
        return candidate;
    }

    /**
     * FR-007: Tạo đơn hàng COD (miễn phí vận chuyển 0đ), trạng thái mặc định Pending.
     */
    @Transactional
    public Order createCodOrder(CheckoutForm form, List<CartItemDto> cartItems) {
        if (cartItems == null || cartItems.isEmpty()) {
            throw new IllegalStateException("Giỏ hàng đang trống. Vui lòng thêm sản phẩm trước khi đặt hàng.");
        }

        BigDecimal total = BigDecimal.ZERO;
        String orderId = generateOrderId();
        Order order = new Order(
                orderId,
                form.getCustomerName().trim(),
                form.getPhone().trim(),
                form.getAddress().trim(),
                BigDecimal.ZERO
        );
        order.setCreatedAt(LocalDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh")));

        for (CartItemDto cartItem : cartItems) {
            Product product = productRepository.findById(cartItem.getProductId())
                    .orElseThrow(() -> new IllegalStateException(
                            "Sản phẩm \"" + cartItem.getName() + "\" không còn tồn tại trong hệ thống."));
            int qty = Math.max(1, Math.min(99, cartItem.getQuantity()));
            BigDecimal unitPrice = product.getPrice();
            OrderItem item = new OrderItem(product, qty, unitPrice);
            order.addItem(item);
            total = total.add(unitPrice.multiply(BigDecimal.valueOf(qty)));
        }

        order.setTotalAmount(total);
        return orderRepository.save(order);
    }

    public Optional<Order> findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }
        return orderRepository.findById(id.trim().toUpperCase());
    }

    /**
     * FR-005: Tra cứu đơn hàng bằng mã đơn hoặc số điện thoại.
     */
    public List<Order> trackOrders(String query) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        String trimmed = query.trim();
        Optional<Order> byId = orderRepository.findById(trimmed.toUpperCase());
        if (byId.isPresent()) {
            return List.of(byId.get());
        }
        if (trimmed.matches("^0\\d{9,10}$")) {
            return orderRepository.findByPhoneOrderByCreatedAtDesc(trimmed);
        }
        return List.of();
    }

    /**
     * FR-008 & RULE-001: Khách hàng hủy đơn trong vòng 2 giờ (120 phút) khi đơn đang Pending.
     */
    @Transactional
    public Order cancelOrderByCustomer(String orderId) {
        Order order = orderRepository.findById(orderId.trim().toUpperCase())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đơn hàng " + orderId + "."));

        if (order.getStatus() == OrderStatus.Cancelled) {
            throw new IllegalStateException("Đơn hàng này đã được hủy trước đó.");
        }
        if (order.getStatus() != OrderStatus.Pending) {
            throw new IllegalStateException("Không thể hủy đơn hàng đã chuyển sang trạng thái " + order.getStatus().getLabel() + ".");
        }
        if (!order.isCancellable()) {
            throw new IllegalStateException("Đã quá thời hạn 2 giờ kể từ lúc đặt hàng nên không thể hủy đơn (RULE-001).");
        }

        order.setStatus(OrderStatus.Cancelled);
        return orderRepository.save(order);
    }

    /**
     * RULE-004: Chuyển đổi trạng thái một chiều Pending -> Shipping -> Done.
     */
    @Transactional
    public Order updateOrderStatus(String orderId, OrderStatus targetStatus) {
        Order order = orderRepository.findById(orderId.trim().toUpperCase())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đơn hàng " + orderId + "."));

        if (!order.getStatus().canTransitionTo(targetStatus)) {
            throw new IllegalStateException(
                    "Không thể chuyển trạng thái từ \"" + order.getStatus().getLabel()
                            + "\" sang \"" + (targetStatus != null ? targetStatus.getLabel() : "null")
                            + "\" (RULE-004)."
            );
        }

        order.setStatus(targetStatus);
        return orderRepository.save(order);
    }

    public List<Order> findAll(OrderStatus statusFilter) {
        if (statusFilter != null) {
            return orderRepository.findByStatusOrderByCreatedAtDesc(statusFilter);
        }
        return orderRepository.findAllByOrderByCreatedAtDesc();
    }

    /**
     * OBJ-001: Tổng doanh thu của các đơn hàng ở trạng thái Done.
     */
    public RevenueSummaryDto getRevenueSummary() {
        BigDecimal revenue = orderRepository.sumTotalAmountByStatus(OrderStatus.Done);
        return new RevenueSummaryDto(
                revenue,
                monthlyTarget,
                orderRepository.countByStatus(OrderStatus.Pending),
                orderRepository.countByStatus(OrderStatus.Shipping),
                orderRepository.countByStatus(OrderStatus.Done),
                orderRepository.countByStatus(OrderStatus.Cancelled),
                productRepository.count()
        );
    }
}
