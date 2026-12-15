package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.KhuyenMai;
import com.quanlybandienthoai.service.KhuyenMaiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/khuyenmai")
public class KhuyenMaiController {

    private final KhuyenMaiService khuyenMaiService;

    public KhuyenMaiController(KhuyenMaiService khuyenMaiService) {
        this.khuyenMaiService = khuyenMaiService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("activePage", "khuyenmai");
        model.addAttribute("promos", khuyenMaiService.search(keyword));
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("activeCount", khuyenMaiService.findActive().size());
        return "khuyenmai";
    }

    @PostMapping("/add")
    public String add(@RequestParam String maGiamGia,
                      @RequestParam String tenChuongTrinh,
                      @RequestParam int phanTramGiam,
                      @RequestParam String ngayBatDau,
                      @RequestParam String ngayKetThuc,
                      @RequestParam(defaultValue = "false") boolean trangThai,
                      RedirectAttributes redirectAttributes) {
        try {
            KhuyenMai km = khuyenMaiService.create(maGiamGia, tenChuongTrinh, phanTramGiam, ngayBatDau, ngayKetThuc, trangThai);
            redirectAttributes.addFlashAttribute("success",
                    "Đã tạo mã giảm giá " + km.getMaGiamGia() + " (-" + km.getPhanTramGiam() + "%)");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể tạo mã giảm giá: " + e.getMessage());
        }
        return "redirect:/khuyenmai";
    }

    @PostMapping("/update")
    public String update(@RequestParam String maGiamGia,
                         @RequestParam String tenChuongTrinh,
                         @RequestParam int phanTramGiam,
                         @RequestParam String ngayBatDau,
                         @RequestParam String ngayKetThuc,
                         @RequestParam(defaultValue = "false") boolean trangThai,
                         RedirectAttributes redirectAttributes) {
        try {
            khuyenMaiService.update(maGiamGia, tenChuongTrinh, phanTramGiam, ngayBatDau, ngayKetThuc, trangThai);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật mã giảm giá " + maGiamGia);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cập nhật thất bại: " + e.getMessage());
        }
        return "redirect:/khuyenmai";
    }

    @PostMapping("/toggle")
    public String toggle(@RequestParam String maGiamGia, RedirectAttributes redirectAttributes) {
        khuyenMaiService.toggleStatus(maGiamGia);
        redirectAttributes.addFlashAttribute("success", "Đã đổi trạng thái mã giảm giá " + maGiamGia);
        return "redirect:/khuyenmai";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String maGiamGia, RedirectAttributes redirectAttributes) {
        if (khuyenMaiService.delete(maGiamGia)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa mã giảm giá " + maGiamGia);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy mã giảm giá " + maGiamGia);
        }
        return "redirect:/khuyenmai";
    }
}
