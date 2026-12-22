package com.minishop.controller;

import com.minishop.entity.Product;
import com.minishop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    private final ProductService productService;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * SCR-001 & FR-001: Trang chủ, hiển thị danh sách sản phẩm và tìm kiếm theo từ khóa.
     */
    @GetMapping({"/", "/products"})
    public String home(@RequestParam(value = "q", required = false) String keyword, Model model) {
        List<Product> products = productService.searchProducts(keyword);
        model.addAttribute("products", products);
        model.addAttribute("keyword", keyword != null ? keyword.trim() : "");
        model.addAttribute("totalFound", products.size());
        return "index";
    }
}
