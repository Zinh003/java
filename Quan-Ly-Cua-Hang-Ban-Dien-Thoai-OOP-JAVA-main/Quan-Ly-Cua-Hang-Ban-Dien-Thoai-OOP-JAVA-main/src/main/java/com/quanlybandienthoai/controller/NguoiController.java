package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.KhachHang;
import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.entity.QuanLy;
import com.quanlybandienthoai.service.NguoiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections;

@Controller
@RequestMapping("/nguoi")
public class NguoiController {

    private final NguoiService nguoiService;

    public NguoiController(NguoiService nguoiService) {
        this.nguoiService = nguoiService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String tab,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String role,
                       HttpSession session,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        Nguoi currentUser = resolveCurrentUser(session);
        boolean admin = currentUser instanceof QuanLy;

        String effectiveTab;
        if (!admin) {
            if ("nhanvien".equalsIgnoreCase(tab)) {
                redirectAttributes.addFlashAttribute("error", "Bạn không có quyền truy cập Quản lý Nhân viên.");
                return "redirect:/nguoi?tab=khachhang";
            }
            effectiveTab = "khachhang";
        } else {
            effectiveTab = (tab == null || tab.isBlank()) ? "nhanvien" : tab;
        }

        model.addAttribute("activePage", "nguoi");
        model.addAttribute("tab", effectiveTab);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("role", role == null ? "" : role);
        model.addAttribute("employees", admin
                ? nguoiService.searchNhanVien("nhanvien".equals(effectiveTab) ? keyword : null, role)
                : Collections.emptyList());
        model.addAttribute("customers", nguoiService.searchKhachHang(
                "khachhang".equals(effectiveTab) ? keyword : null));
        model.addAttribute("totalEmployees", admin ? nguoiService.findAllNhanVien().size() : 0);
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
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        if (!(resolveCurrentUser(session) instanceof QuanLy)) {
            redirectAttributes.addFlashAttribute("error", "Chỉ Quản lý mới được phép thêm nhân viên.");
            return "redirect:/nguoi?tab=khachhang";
        }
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
                         @RequestParam(defaultValue = "khachhang") String tab,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {
        Nguoi currentUser = resolveCurrentUser(session);
        boolean admin = currentUser instanceof QuanLy;
        Nguoi target = nguoiService.findById(id);

        if (!admin && !(target instanceof KhachHang)) {
            redirectAttributes.addFlashAttribute("error", "Bạn chỉ được phép sửa thông tin Khách hàng.");
            return "redirect:/nguoi?tab=khachhang";
        }
        try {
            nguoiService.updateNguoi(id, hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password, admin ? mucLuong : null);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật thông tin tài khoản " + id);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cập nhật thất bại: " + e.getMessage());
        }
        return "redirect:/nguoi?tab=" + (admin ? tab : "khachhang");
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String id,
                         @RequestParam(defaultValue = "khachhang") String tab,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {
        Nguoi currentUser = resolveCurrentUser(session);
        boolean admin = currentUser instanceof QuanLy;
        Nguoi target = nguoiService.findById(id);

        if (!admin && !(target instanceof KhachHang)) {
            redirectAttributes.addFlashAttribute("error", "Bạn chỉ được phép xóa tài khoản Khách hàng.");
            return "redirect:/nguoi?tab=khachhang";
        }
        try {
            if (nguoiService.deleteById(id)) {
                redirectAttributes.addFlashAttribute("success", "Đã xóa tài khoản " + id);
            } else {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy tài khoản " + id);
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/nguoi?tab=" + (admin ? tab : "khachhang");
    }

    private Nguoi resolveCurrentUser(HttpSession session) {
        Object uid = session.getAttribute(GlobalModelAdvice.SESSION_USER_ID);
        if (uid instanceof String id) {
            return nguoiService.findById(id);
        }
        return null;
    }
}
