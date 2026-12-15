package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.DienThoai;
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
                       @RequestParam(required = false) String loaiSanPham,
                       @RequestParam(required = false) String loaiHang,
                       Model model) {
        model.addAttribute("activePage", "dienthoai");
        model.addAttribute("phones", dienThoaiService.search(keyword, loaiSanPham, loaiHang));
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("loaiSanPham", loaiSanPham == null ? "" : loaiSanPham);
        model.addAttribute("loaiHang", loaiHang == null ? "" : loaiHang);
        model.addAttribute("brands", dienThoaiService.findAllBrands());
        model.addAttribute("nsxList", nhaSXService.findAll());
        model.addAttribute("nccList", nhaCungCapService.findAll());
        model.addAttribute("totalStock", dienThoaiService.getTotalStock());
        return "dienthoai";
    }

    @PostMapping("/add")
    public String add(@RequestParam(defaultValue = "DienThoai") String loaiSanPham,
                      @RequestParam String loaiHang,
                      @RequestParam String tenDienThoai,
                      @RequestParam String maNSX,
                      @RequestParam String color,
                      @RequestParam int giathanh,
                      @RequestParam(defaultValue = "0") int giaNhap,
                      @RequestParam(defaultValue = "0") int giaNiemYet,
                      @RequestParam String theHe,
                      @RequestParam String maNhaCungCap,
                      @RequestParam int soLuong,
                      @RequestParam(required = false) String heDieuHanh,
                      @RequestParam(required = false) String imageUrl,
                      @RequestParam(required = false) String cauHinh,
                      RedirectAttributes redirectAttributes) {
        try {
            DienThoai dt = dienThoaiService.add(loaiSanPham, loaiHang, tenDienThoai, maNSX, color,
                    giathanh, giaNhap, giaNiemYet, theHe, maNhaCungCap, soLuong, heDieuHanh, imageUrl, cauHinh);
            redirectAttributes.addFlashAttribute("success",
                    "Đã thêm sản phẩm " + dt.getTenDienThoai() + " (" + dt.getMaDienThoai() + ")");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể thêm sản phẩm: " + e.getMessage());
        }
        return "redirect:/dienthoai";
    }

    @PostMapping("/update")
    public String update(@RequestParam String maDienThoai,
                         @RequestParam(defaultValue = "DienThoai") String loaiSanPham,
                         @RequestParam String loaiHang,
                         @RequestParam String tenDienThoai,
                         @RequestParam String maNSX,
                         @RequestParam String color,
                         @RequestParam int giathanh,
                         @RequestParam(defaultValue = "0") int giaNhap,
                         @RequestParam(defaultValue = "0") int giaNiemYet,
                         @RequestParam String theHe,
                         @RequestParam String maNhaCungCap,
                         @RequestParam int soLuong,
                         @RequestParam(required = false) String heDieuHanh,
                         @RequestParam(required = false) String imageUrl,
                         @RequestParam(required = false) String cauHinh,
                         RedirectAttributes redirectAttributes) {
        try {
            dienThoaiService.update(maDienThoai, loaiSanPham, loaiHang, tenDienThoai, maNSX, color,
                    giathanh, giaNhap, giaNiemYet, theHe, maNhaCungCap, soLuong, heDieuHanh, imageUrl, cauHinh);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật sản phẩm " + maDienThoai);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cập nhật thất bại: " + e.getMessage());
        }
        return "redirect:/dienthoai";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String maDienThoai, RedirectAttributes redirectAttributes) {
        if (dienThoaiService.delete(maDienThoai)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa sản phẩm " + maDienThoai);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy sản phẩm " + maDienThoai);
        }
        return "redirect:/dienthoai";
    }
}
