package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.service.HoaDonService;
import com.quanlybandienthoai.service.NguoiService;
import com.quanlybandienthoai.service.PhieuXuatService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAdvice {

    public static final String SESSION_USER_ID = "LOGGED_IN_USER_ID";

    private final NguoiService nguoiService;
    private final HoaDonService hoaDonService;
    private final PhieuXuatService phieuXuatService;

    public GlobalModelAdvice(NguoiService nguoiService,
                             HoaDonService hoaDonService,
                             PhieuXuatService phieuXuatService) {
        this.nguoiService = nguoiService;
        this.hoaDonService = hoaDonService;
        this.phieuXuatService = phieuXuatService;
    }

    @ModelAttribute("currentUser")
    public Nguoi currentUser(HttpSession session) {
        Object uid = session.getAttribute(SESSION_USER_ID);
        if (uid instanceof String id) {
            Nguoi found = nguoiService.findById(id);
            if (found != null) {
                return found;
            }
        }
        // Mac dinh dung tai khoan Quan ly (admin) de de dang thao tac tren web
        Nguoi admin = nguoiService.findById("admin");
        if (admin != null) {
            return admin;
        }
        return nguoiService.findAll().stream().findFirst().orElse(null);
    }

    @ModelAttribute("pendingInvoiceCount")
    public long pendingInvoiceCount() {
        return hoaDonService.countByStatus("Dang cho xac nhan");
    }

    @ModelAttribute("pendingExportCount")
    public long pendingExportCount() {
        return phieuXuatService.countPending();
    }
}
