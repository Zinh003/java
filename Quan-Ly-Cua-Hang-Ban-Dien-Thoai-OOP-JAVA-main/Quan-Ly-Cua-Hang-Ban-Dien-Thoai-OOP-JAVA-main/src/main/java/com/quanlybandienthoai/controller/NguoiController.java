package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.service.NguoiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/nguoi")
public class NguoiController {

    private final NguoiService nguoiService;

    public NguoiController(NguoiService nguoiService) {
        this.nguoiService = nguoiService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "nhanvien") String tab,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String role,
                       Model model) {
        model.addAttribute("activePage", "nguoi");
        model.addAttribute("tab", tab);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("role", role == null ? "" : role);
        model.addAttribute("employees", nguoiService.searchNhanVien(
                "nhanvien".equals(tab) ? keyword : null, role));
        model.addAttribute("customers", nguoiService.searchKhachHang(
                "khachhang".equals(tab) ? keyword : null));
        model.addAttribute("totalEmployees", nguoiService.findAllNhanVien().size());
        model.addAttribute("totalCustomers", nguoiService.findAllKhachHang().size());
        return "nguoi";
    }

    @PostMapping("/nhanvien/add")
    public String addNhanVien(@RequestParam String chucVu,
                              @RequestParam String id,
                              @RequestParam String hoTen,
                              @RequestParam String diaChi,
                              @RequestParam String sdt,
                              @RequestParam String ngaySinh,
                              @RequestParam String gioiTinh,
                              @RequestParam String cmnd,
                              @RequestParam String password,
                              @RequestParam int mucLuong,
                              RedirectAttributes redirectAttributes) {
        try {
            nguoiService.createNhanVien(chucVu, id.trim(), hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password, mucLuong);
            redirectAttributes.addFlashAttribute("success", "Đã thêm nhân viên " + hoTen);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể thêm nhân viên: " + e.getMessage());
        }
        return "redirect:/nguoi?tab=nhanvien";
    }

    @PostMapping("/khachhang/add")
    public String addKhachHang(@RequestParam String id,
                               @RequestParam String hoTen,
                               @RequestParam String diaChi,
                               @RequestParam String sdt,
                               @RequestParam String ngaySinh,
                               @RequestParam String gioiTinh,
                               @RequestParam String cmnd,
                               @RequestParam String password,
                               RedirectAttributes redirectAttributes) {
        try {
            nguoiService.createKhachHang(id.trim(), hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password);
            redirectAttributes.addFlashAttribute("success", "Đã thêm khách hàng " + hoTen);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể thêm khách hàng: " + e.getMessage());
        }
        return "redirect:/nguoi?tab=khachhang";
    }

    @PostMapping("/update")
    public String update(@RequestParam String id,
                         @RequestParam String hoTen,
                         @RequestParam String diaChi,
                         @RequestParam String sdt,
                         @RequestParam String ngaySinh,
                         @RequestParam String gioiTinh,
                         @RequestParam String cmnd,
                         @RequestParam(required = false) String password,
                         @RequestParam(required = false) Integer mucLuong,
                         @RequestParam(defaultValue = "nhanvien") String tab,
                         RedirectAttributes redirectAttributes) {
        try {
            nguoiService.updateNguoi(id, hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password, mucLuong);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật thông tin tài khoản " + id);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cập nhật thất bại: " + e.getMessage());
        }
        return "redirect:/nguoi?tab=" + tab;
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String id,
                         @RequestParam(defaultValue = "nhanvien") String tab,
                         RedirectAttributes redirectAttributes) {
        try {
            if (nguoiService.deleteById(id)) {
                redirectAttributes.addFlashAttribute("success", "Đã xóa tài khoản " + id);
            } else {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy tài khoản " + id);
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/nguoi?tab=" + tab;
    }
}
