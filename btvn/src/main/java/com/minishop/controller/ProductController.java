package com.minishop.controller;

import com.minishop.entity.Product;
import com.minishop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * SCR-002 & FR-002: Xem chi tiết sản phẩm. Nếu không tồn tại/bị xóa thì báo lỗi và về trang chủ.
     */
    @GetMapping("/products/{id}")
    public String detail(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Product> productOpt = productService.findById(id);
        if (productOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Sản phẩm không tồn tại hoặc đã bị xóa.");
            return "redirect:/";
        }
        Product product = productOpt.get();
        model.addAttribute("product", product);
        model.addAttribute("relatedProducts", productService.findAll().stream()
                .filter(p -> !p.getId().equals(id))
                .limit(4)
                .toList());
        return "product-detail";
    }
}
