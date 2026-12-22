package com.minishop.controller;

import com.minishop.dto.CartItemDto;
import com.minishop.dto.CheckoutForm;
import com.minishop.entity.Order;
import com.minishop.service.CartService;
import com.minishop.service.OrderService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    private final CartService cartService;
    private final OrderService orderService;

    public CheckoutController(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    /**
     * SCR-004: Màn hình thanh toán COD.
     */
    @GetMapping
    public String checkoutPage(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        if (cartService.isEmpty(session)) {
            redirectAttributes.addFlashAttribute("warningMessage", "Giỏ hàng đang trống. Vui lòng chọn sản phẩm trước khi thanh toán.");
            return "redirect:/";
        }
        model.addAttribute("checkoutForm", new CheckoutForm());
        model.addAttribute("items", cartService.getItems(session));
        model.addAttribute("totalAmount", cartService.getTotalAmount(session));
        model.addAttribute("shippingFee", 0L);
        return "checkout";
    }

    /**
     * FR-007: Lưu thông tin thanh toán COD, sinh mã đơn duy nhất, làm trống giỏ hàng.
     */
    @PostMapping
    public String submitCheckout(@Valid @ModelAttribute("checkoutForm") CheckoutForm checkoutForm,
                                 BindingResult bindingResult,
                                 HttpSession session,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        List<CartItemDto> items = cartService.getItems(session);
        if (items.isEmpty()) {
            redirectAttributes.addFlashAttribute("warningMessage", "Giỏ hàng đang trống. Vui lòng thêm sản phẩm.");
            return "redirect:/";
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("items", items);
            model.addAttribute("totalAmount", cartService.getTotalAmount(session));
            model.addAttribute("shippingFee", 0L);
            return "checkout";
        }
        try {
            Order created = orderService.createCodOrder(checkoutForm, items);
            cartService.clear(session);
            return "redirect:/checkout/success/" + created.getId();
        } catch (IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/cart";
        }
    }

    @GetMapping("/success/{orderId}")
    public String orderSuccess(@PathVariable String orderId, Model model, RedirectAttributes redirectAttributes) {
        Optional<Order> orderOpt = orderService.findById(orderId);
        if (orderOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy thông tin đơn hàng.");
            return "redirect:/";
        }
        model.addAttribute("order", orderOpt.get());
        return "order-success";
    }
}
