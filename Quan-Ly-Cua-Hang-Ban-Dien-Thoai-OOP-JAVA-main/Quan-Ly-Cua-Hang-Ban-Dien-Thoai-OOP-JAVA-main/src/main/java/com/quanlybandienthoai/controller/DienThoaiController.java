package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.service.DienThoaiService;
import com.quanlybandienthoai.service.NhaCungCapService;
import com.quanlybandienthoai.service.NhaSXService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dienthoai")
public class DienThoaiController {

    private final DienThoaiService dienThoaiService;
    private final NhaSXService nhaSXService;
    private final NhaCungCapService nhaCungCapService;

    public DienThoaiController(DienThoaiService dienThoaiService,
                               NhaSXService nhaSXService,
                               NhaCungCapService nhaCungCapService) {
        this.dienThoaiService = dienThoaiService;
        this.nhaSXService = nhaSXService;
        this.nhaCungCapService = nhaCungCapService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String loaiHang,
                       Model model) {
        model.addAttribute("activePage", "dienthoai");
        model.addAttribute("phones", dienThoaiService.search(keyword, loaiHang));
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("loaiHang", loaiHang == null ? "" : loaiHang);
        model.addAttribute("nsxList", nhaSXService.findAll());
        model.addAttribute("nccList", nhaCungCapService.findAll());
        model.addAttribute("totalStock", dienThoaiService.getTotalStock());
        return "dienthoai";
    }

    @PostMapping("/add")
    public String add(@RequestParam String loaiHang,
                      @RequestParam String tenDienThoai,
                      @RequestParam String maNSX,
                      @RequestParam String color,
                      @RequestParam int giathanh,
                      @RequestParam String theHe,
                      @RequestParam String maNhaCungCap,
                      @RequestParam int soLuong,
                      RedirectAttributes redirectAttributes) {
        try {
            var dt = dienThoaiService.add(loaiHang, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
            redirectAttributes.addFlashAttribute("success", "Đã thêm điện thoại " + dt.getTenDienThoai() + " (" + dt.getMaDienThoai() + ")");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể thêm điện thoại: " + e.getMessage());
        }
        return "redirect:/dienthoai";
    }

    @PostMapping("/update")
    public String update(@RequestParam String maDienThoai,
                         @RequestParam String loaiHang,
                         @RequestParam String tenDienThoai,
                         @RequestParam String maNSX,
                         @RequestParam String color,
                         @RequestParam int giathanh,
                         @RequestParam String theHe,
                         @RequestParam String maNhaCungCap,
                         @RequestParam int soLuong,
                         RedirectAttributes redirectAttributes) {
        try {
            dienThoaiService.update(maDienThoai, loaiHang, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật điện thoại " + maDienThoai);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cập nhật thất bại: " + e.getMessage());
        }
        return "redirect:/dienthoai";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String maDienThoai, RedirectAttributes redirectAttributes) {
        if (dienThoaiService.delete(maDienThoai)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa điện thoại " + maDienThoai);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy điện thoại " + maDienThoai);
        }
        return "redirect:/dienthoai";
    }
}
