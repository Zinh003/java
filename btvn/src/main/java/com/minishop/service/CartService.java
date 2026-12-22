package com.minishop.service;

import com.minishop.dto.CartItemDto;
import com.minishop.entity.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CartService {

    public static final String CART_SESSION_KEY = "MINISHOP_CART";
    public static final int MIN_QUANTITY = 1;
    public static final int MAX_QUANTITY = 99;

    @SuppressWarnings("unchecked")
    private Map<Long, CartItemDto> getCartMap(HttpSession session) {
        Object obj = session.getAttribute(CART_SESSION_KEY);
        if (obj instanceof Map<?, ?>) {
            return (Map<Long, CartItemDto>) obj;
        }
        Map<Long, CartItemDto> cart = new LinkedHashMap<>();
        session.setAttribute(CART_SESSION_KEY, cart);
        return cart;
    }

    public List<CartItemDto> getItems(HttpSession session) {
        return new ArrayList<>(getCartMap(session).values());
    }

    /**
     * FR-003: Thêm sản phẩm vào giỏ. Nếu đã có thì cộng dồn +quantity, tối đa 99.
     */
    public boolean addToCart(HttpSession session, Product product, int quantityToAdd) {
        Map<Long, CartItemDto> cart = getCartMap(session);
        int safeAdd = Math.max(1, quantityToAdd);
        CartItemDto existing = cart.get(product.getId());
        boolean capped = false;
        if (existing == null) {
            int finalQty = Math.min(MAX_QUANTITY, safeAdd);
            capped = safeAdd > MAX_QUANTITY;
            cart.put(product.getId(), new CartItemDto(
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getImageUrl(),
                    finalQty
            ));
        } else {
            int updatedQty = existing.getQuantity() + safeAdd;
            if (updatedQty > MAX_QUANTITY) {
                updatedQty = MAX_QUANTITY;
                capped = true;
            }
            existing.setName(product.getName());
            existing.setUnitPrice(product.getPrice());
            existing.setImageUrl(product.getImageUrl());
            existing.setQuantity(updatedQty);
        }
        session.setAttribute(CART_SESSION_KEY, cart);
        return !capped;
    }

    /**
     * FR-004 & RULE-002: Đổi số lượng trong khoảng 1..99.
     */
    public int updateQuantity(HttpSession session, Long productId, int quantity) {
        Map<Long, CartItemDto> cart = getCartMap(session);
        CartItemDto item = cart.get(productId);
        if (item == null) {
            return 0;
        }
        int clamped = Math.max(MIN_QUANTITY, Math.min(MAX_QUANTITY, quantity));
        item.setQuantity(clamped);
        session.setAttribute(CART_SESSION_KEY, cart);
        return clamped;
    }

    public void removeItem(HttpSession session, Long productId) {
        Map<Long, CartItemDto> cart = getCartMap(session);
        cart.remove(productId);
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    public void clear(HttpSession session) {
        session.removeAttribute(CART_SESSION_KEY);
    }

    public int getTotalQuantity(HttpSession session) {
        return getCartMap(session).values().stream()
                .mapToInt(CartItemDto::getQuantity)
                .sum();
    }

    /**
     * RULE-002: Tổng tiền = ∑(Đơn giá × Số lượng), đơn vị VNĐ.
     */
    public BigDecimal getTotalAmount(HttpSession session) {
        return getCartMap(session).values().stream()
                .map(CartItemDto::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean isEmpty(HttpSession session) {
        return getCartMap(session).isEmpty();
    }
}
