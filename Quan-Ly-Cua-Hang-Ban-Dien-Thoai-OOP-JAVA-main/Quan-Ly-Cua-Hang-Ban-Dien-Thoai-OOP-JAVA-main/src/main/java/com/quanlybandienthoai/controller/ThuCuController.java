package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.ThuCu;
import com.quanlybandienthoai.service.ThuCuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/thucu")
public class ThuCuController {

    private final ThuCuService thuCuService;

    public ThuCuController(ThuCuService thuCuService) {
        this.thuCuService = thuCuService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String trangThai,
                       Model model) {
        List<ThuCu> items = thuCuService.search(keyword, trangThai);
        Collections.reverse(items);

        model.addAttribute("activePage", "thucu");
        model.addAttribute("tradeIns", items);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("trangThai", trangThai == null ? "" : trangThai);
        model.addAttribute("totalCount", thuCuService.findAll().size());
        model.addAttribute("waitingCount", thuCuService.findAvailableForTradeIn().size());
        model.addAttribute("oldStockCount", thuCuService.findOldStock().size());
        model.addAttribute("totalValue", thuCuService.getTotalTradeInValue());
        return "thucu";
    }

    @PostMapping("/add")
    public String add(@RequestParam String tenMay,
                      @RequestParam String ngoaiHinh,
                      @RequestParam int phanTramPin,
                      @RequestParam int giaThuMua,
                      @RequestParam(required = false) String ghiChu,
                      RedirectAttributes redirectAttributes) {
        try {
            ThuCu tc = thuCuService.create(tenMay, ngoaiHinh, phanTramPin, giaThuMua, ghiChu);
            redirectAttributes.addFlashAttribute("success",
                    "Đã tiếp nhận định giá máy cũ " + tc.getMaThuCu() + " (" + tc.getTenMay() + ")");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể thêm máy thu cũ: " + e.getMessage());
        }
        return "redirect:/thucu";
    }

    @PostMapping("/update")
    public String update(@RequestParam String maThuCu,
                         @RequestParam String tenMay,
                         @RequestParam String ngoaiHinh,
                         @RequestParam int phanTramPin,
                         @RequestParam int giaThuMua,
                         @RequestParam(required = false) String ghiChu,
                         RedirectAttributes redirectAttributes) {
        try {
            thuCuService.update(maThuCu, tenMay, ngoaiHinh, phanTramPin, giaThuMua, ghiChu);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật máy cũ " + maThuCu);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cập nhật thất bại: " + e.getMessage());
        }
        return "redirect:/thucu";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String maThuCu, RedirectAttributes redirectAttributes) {
        if (thuCuService.delete(maThuCu)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa phiếu thu cũ " + maThuCu);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy phiếu thu cũ " + maThuCu);
        }
        return "redirect:/thucu";
    }
}
