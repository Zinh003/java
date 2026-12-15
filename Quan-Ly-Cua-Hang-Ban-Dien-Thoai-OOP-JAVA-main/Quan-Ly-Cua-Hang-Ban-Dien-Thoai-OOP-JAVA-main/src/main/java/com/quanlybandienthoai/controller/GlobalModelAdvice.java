package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.BaoHanh;
import com.quanlybandienthoai.entity.KhachHang;
import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.entity.NhanVienBanHang;
import com.quanlybandienthoai.entity.NhanVienThuKho;
import com.quanlybandienthoai.entity.QuanLy;
import com.quanlybandienthoai.service.BaoHanhService;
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
    private final BaoHanhService baoHanhService;

    public GlobalModelAdvice(NguoiService nguoiService,
                             HoaDonService hoaDonService,
                             PhieuXuatService phieuXuatService,
                             BaoHanhService baoHanhService) {
        this.nguoiService = nguoiService;
        this.hoaDonService = hoaDonService;
        this.phieuXuatService = phieuXuatService;
        this.baoHanhService = baoHanhService;
    }

    @ModelAttribute("currentUser")
    public Nguoi currentUser(HttpSession session) {
        Object uid = session.getAttribute(SESSION_USER_ID);
        if (uid instanceof String id) {
            return nguoiService.findById(id);
        }
        return null;
    }

    @ModelAttribute("isAdmin")
    public boolean isAdmin(HttpSession session) {
        return currentUser(session) instanceof QuanLy;
    }

    @ModelAttribute("isSales")
    public boolean isSales(HttpSession session) {
        return currentUser(session) instanceof NhanVienBanHang;
    }

    @ModelAttribute("isWarehouse")
    public boolean isWarehouse(HttpSession session) {
        return currentUser(session) instanceof NhanVienThuKho;
    }

    @ModelAttribute("isCustomer")
    public boolean isCustomer(HttpSession session) {
        return currentUser(session) instanceof KhachHang;
    }

    @ModelAttribute("pendingInvoiceCount")
    public long pendingInvoiceCount() {
        return hoaDonService.countByStatus("Dang cho xac nhan");
    }

    @ModelAttribute("pendingExportCount")
    public long pendingExportCount() {
        return phieuXuatService.countPending();
    }

    @ModelAttribute("repairingWarrantyCount")
    public long repairingWarrantyCount() {
        return baoHanhService.countByStatus(BaoHanh.TRANG_THAI_DANG_SUA);
    }
}
