package com.minishop.controller;

import com.minishop.dto.ProductForm;
import com.minishop.entity.Product;
import com.minishop.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    private final ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * FR-006: Danh sách sản phẩm quản trị (chỉ ROLE_OWNER).
     */
    @GetMapping
    public String list(Model model) {
        List<Product> products = productService.findAll();
        Map<Long, Boolean> usedInOrderMap = new HashMap<>();
        for (Product p : products) {
            usedInOrderMap.put(p.getId(), productService.isProductUsedInOrders(p.getId()));
        }
        model.addAttribute("products", products);
        model.addAttribute("usedInOrderMap", usedInOrderMap);
        return "admin/products";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("productForm", new ProductForm());
        model.addAttribute("isEdit", false);
        return "admin/product-form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute("productForm") ProductForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "admin/product-form";
        }
        try {
            productService.createProduct(form);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã thêm sản phẩm \"" + form.getName().trim() + "\" thành công.");
            return "redirect:/admin/products";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("isEdit", false);
            return "admin/product-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Product> productOpt = productService.findById(id);
        if (productOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy sản phẩm.");
            return "redirect:/admin/products";
        }
        Product p = productOpt.get();
        ProductForm form = new ProductForm();
        form.setId(p.getId());
        form.setName(p.getName());
        form.setPrice(p.getPrice());
        form.setImageUrl(p.getImageUrl());
        form.setDescription(p.getDescription());

        model.addAttribute("productForm", form);
        model.addAttribute("isEdit", true);
        return "admin/product-form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("productForm") ProductForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        form.setId(id);
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "admin/product-form";
        }
        try {
            productService.updateProduct(id, form);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã cập nhật sản phẩm \"" + form.getName().trim() + "\" thành công.");
            return "redirect:/admin/products";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("isEdit", true);
            return "admin/product-form";
        }
    }

    /**
     * FR-006 & RULE-003: Xóa sản phẩm (chặn xóa cứng nếu đã từng xuất hiện trong đơn hàng).
     */
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.deleteProduct(id);
            redirectAttributes.addFlashAttribute("successMessage", "Đã xóa sản phẩm thành công.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/products";
    }
}
