package com.quanlybandienthoai.config;

import com.quanlybandienthoai.controller.GlobalModelAdvice;
import com.quanlybandienthoai.controller.LoginController;
import com.quanlybandienthoai.entity.KhachHang;
import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.entity.NhanVienBanHang;
import com.quanlybandienthoai.entity.NhanVienThuKho;
import com.quanlybandienthoai.entity.QuanLy;
import com.quanlybandienthoai.service.NguoiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.FlashMap;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.support.RequestContextUtils;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final NguoiService nguoiService;

    public AuthInterceptor(NguoiService nguoiService) {
        this.nguoiService = nguoiService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        Nguoi user = null;
        if (session != null && session.getAttribute(GlobalModelAdvice.SESSION_USER_ID) instanceof String id) {
            user = nguoiService.findById(id);
        }

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }

        if (user instanceof QuanLy) {
            return true;
        }

        String path = request.getRequestURI();
        String ctx = request.getContextPath();
        if (ctx != null && !ctx.isEmpty() && path.startsWith(ctx)) {
            path = path.substring(ctx.length());
        }

        if (user instanceof NhanVienBanHang) {
            if (isAllowedForSales(path, request)) {
                return true;
            }
            redirectDenied(request, response, "/hoadon",
                    "Nhân viên bán hàng chỉ được truy cập Bán hàng/Hóa đơn, Tra cứu điện thoại và Quản lý khách hàng.");
            return false;
        }

        if (user instanceof NhanVienThuKho) {
            if (path.startsWith("/kho") || path.startsWith("/dienthoai") || path.startsWith("/doitac")) {
                return true;
            }
            redirectDenied(request, response, "/kho",
                    "Nhân viên thủ kho không có quyền truy cập trang này.");
            return false;
        }

        if (user instanceof KhachHang) {
            if (path.startsWith("/hoadon") || "/dienthoai".equals(path)) {
                return true;
            }
            redirectDenied(request, response, "/hoadon",
                    "Tài khoản khách hàng chỉ được xem hóa đơn và tra cứu điện thoại.");
            return false;
        }

        response.sendRedirect(request.getContextPath() + LoginController.defaultHomeFor(user));
        return false;
    }

    private boolean isAllowedForSales(String path, HttpServletRequest request) {
        if (path.startsWith("/hoadon") || path.startsWith("/baohanh") || path.startsWith("/thucu")) {
            return true;
        }
        // Chi duoc tra cuu dien thoai (GET /dienthoai), khong duoc them/sua/xoa
        if ("/dienthoai".equals(path) && "GET".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        // Chi duoc quan ly khach hang trong /nguoi, cam nhan vien
        if ("/nguoi".equals(path)) {
            String tab = request.getParameter("tab");
            return tab == null || "khachhang".equalsIgnoreCase(tab);
        }
        return "/nguoi/khachhang/add".equals(path)
                || "/nguoi/update".equals(path)
                || "/nguoi/delete".equals(path);
    }

    private void redirectDenied(HttpServletRequest request,
                                HttpServletResponse response,
                                String targetPath,
                                String message) throws Exception {
        FlashMap flashMap = RequestContextUtils.getOutputFlashMap(request);
        if (flashMap != null) {
            flashMap.put("error", message);
            RequestContextUtils.getFlashMapManager(request).saveOutputFlashMap(flashMap, request, response);
        }
        response.sendRedirect(request.getContextPath() + targetPath);
    }
}
