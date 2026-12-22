package com.minishop.controller;

import com.minishop.entity.Product;
import com.minishop.service.CartService;
import com.minishop.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final ProductService productService;

    public CartController(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }

    /**
     * SCR-003: Hiển thị giỏ hàng.
     */
    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        model.addAttribute("items", cartService.getItems(session));
        model.addAttribute("totalAmount", cartService.getTotalAmount(session));
        model.addAttribute("shippingFee", 0L);
        return "cart";
    }

    /**
     * FR-003: Thêm sản phẩm vào giỏ hàng (mặc định SL = 1, tối đa 99).
     */
    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId,
                            @RequestParam(defaultValue = "1") int quantity,
                            @RequestParam(required = false) String redirectTo,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        Optional<Product> productOpt = productService.findById(productId);
        if (productOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Sản phẩm không tồn tại hoặc đã bị xóa.");
            return "redirect:/";
        }
        Product product = productOpt.get();
        boolean ok = cartService.addToCart(session, product, quantity);
        if (ok) {
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã thêm \"" + product.getName() + "\" vào giỏ hàng.");
        } else {
            redirectAttributes.addFlashAttribute("warningMessage",
                    "Số lượng mỗi sản phẩm trong giỏ tối đa là 99 (đã giữ ở mức 99).");
        }
        if ("cart".equals(redirectTo)) {
            return "redirect:/cart";
        }
        if ("detail".equals(redirectTo)) {
            return "redirect:/products/" + productId;
        }
        return "redirect:/cart";
    }

    /**
     * FR-004 & RULE-002: Cập nhật số lượng sản phẩm trong giỏ (1..99).
     */
    @PostMapping("/update")
    public String updateQuantity(@RequestParam Long productId,
                                 @RequestParam int quantity,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        if (quantity < 1) {
            cartService.updateQuantity(session, productId, 1);
            redirectAttributes.addFlashAttribute("warningMessage",
                    "Số lượng tối thiểu là 1. Nếu muốn bỏ sản phẩm, vui lòng nhấn nút Xóa.");
        } else if (quantity > 99) {
            cartService.updateQuantity(session, productId, 99);
            redirectAttributes.addFlashAttribute("warningMessage",
                    "Số lượng tối đa cho mỗi sản phẩm là 99.");
        } else {
            cartService.updateQuantity(session, productId, quantity);
            redirectAttributes.addFlashAttribute("successMessage", "Đã cập nhật số lượng giỏ hàng.");
        }
        return "redirect:/cart";
    }

    /**
     * FR-004: Xóa sản phẩm khỏi giỏ hàng.
     */
    @PostMapping("/remove")
    public String removeItem(@RequestParam Long productId,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        cartService.removeItem(session, productId);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa sản phẩm khỏi giỏ hàng.");
        return "redirect:/cart";
    }
}
