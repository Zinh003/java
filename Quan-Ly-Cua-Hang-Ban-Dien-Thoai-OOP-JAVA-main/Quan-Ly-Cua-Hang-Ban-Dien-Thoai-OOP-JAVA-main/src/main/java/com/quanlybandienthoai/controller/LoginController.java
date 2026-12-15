package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.entity.NhanVienBanHang;
import com.quanlybandienthoai.entity.NhanVienThuKho;
import com.quanlybandienthoai.entity.QuanLy;
import com.quanlybandienthoai.service.NguoiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

    private final NguoiService nguoiService;

    public LoginController(NguoiService nguoiService) {
        this.nguoiService = nguoiService;
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session, Model model) {
        Object uid = session.getAttribute(GlobalModelAdvice.SESSION_USER_ID);
        if (uid instanceof String id) {
            Nguoi existing = nguoiService.findById(id);
            if (existing != null) {
                return "redirect:" + defaultHomeFor(existing);
            }
        }
        model.addAttribute("activePage", "login");
        model.addAttribute("accounts", nguoiService.findAll());
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String id,
                          @RequestParam String password,
                          HttpSession session,
                          RedirectAttributes redirectAttributes) {
        Nguoi user = nguoiService.login(id.trim(), password);
        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
            return "redirect:/login";
        }
        session.setAttribute(GlobalModelAdvice.SESSION_USER_ID, user.getId());
        redirectAttributes.addFlashAttribute("success",
                "Đăng nhập thành công: " + user.getHoTen() + " (" + user.getVaiTro() + ")");
        return "redirect:" + defaultHomeFor(user);
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String id,
                             @RequestParam String hoTen,
                             @RequestParam String diaChi,
                             @RequestParam String sdt,
                             @RequestParam String ngaySinh,
                             @RequestParam String gioiTinh,
                             @RequestParam String cmnd,
                             @RequestParam String password,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        try {
            nguoiService.createKhachHang(id.trim(), hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password);
            session.setAttribute(GlobalModelAdvice.SESSION_USER_ID, id.trim());
            redirectAttributes.addFlashAttribute("success", "Đăng ký tài khoản khách hàng thành công!");
            return "redirect:/hoadon";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("success", "Bạn đã đăng xuất khỏi hệ thống.");
        return "redirect:/login";
    }

    public static String defaultHomeFor(Nguoi user) {
        if (user instanceof QuanLy) {
            return "/";
        }
        if (user instanceof NhanVienThuKho) {
            return "/kho";
        }
        if (user instanceof NhanVienBanHang) {
            return "/hoadon";
        }
        return "/hoadon";
    }
}
