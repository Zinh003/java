package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.BaoHanh;
import com.quanlybandienthoai.entity.ChiTietHoaDon;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.service.BaoHanhService;
import com.quanlybandienthoai.service.DienThoaiService;
import com.quanlybandienthoai.service.HoaDonService;
import com.quanlybandienthoai.service.NguoiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/baohanh")
public class BaoHanhController {

    private final BaoHanhService baoHanhService;
    private final HoaDonService hoaDonService;
    private final DienThoaiService dienThoaiService;
    private final NguoiService nguoiService;

    public BaoHanhController(BaoHanhService baoHanhService,
                             HoaDonService hoaDonService,
                             DienThoaiService dienThoaiService,
                             NguoiService nguoiService) {
        this.baoHanhService = baoHanhService;
        this.hoaDonService = hoaDonService;
        this.dienThoaiService = dienThoaiService;
        this.nguoiService = nguoiService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String trangThai,
                       Model model) {
        List<BaoHanh> warranties = baoHanhService.search(keyword, trangThai);
        Collections.reverse(warranties);

        List<HoaDon> invoices = hoaDonService.findAll();
        Collections.reverse(invoices);

        Map<String, String> invoicePhoneMap = new HashMap<>();
        Map<String, String> invoiceFirstDeviceMap = new HashMap<>();
        for (HoaDon hd : invoices) {
            Nguoi kh = nguoiService.findById(hd.getMakh());
            if (kh != null && kh.getSDT() != null) {
                invoicePhoneMap.put(hd.getMahd(), kh.getSDT());
            }
            if (hd.getDsCTHD() != null && hd.getDsCTHD().getCthd() != null && !hd.getDsCTHD().getCthd().isEmpty()) {
                ChiTietHoaDon first = hd.getDsCTHD().getCthd().get(0);
                invoiceFirstDeviceMap.put(hd.getMahd(), first.getMadienthoai());
            }
        }

        model.addAttribute("activePage", "baohanh");
        model.addAttribute("warranties", warranties);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("trangThai", trangThai == null ? "" : trangThai);
        model.addAttribute("invoices", invoices);
        model.addAttribute("phones", dienThoaiService.findAll());
        model.addAttribute("invoicePhoneMap", invoicePhoneMap);
        model.addAttribute("invoiceFirstDeviceMap", invoiceFirstDeviceMap);
        model.addAttribute("totalCount", baoHanhService.findAll().size());
        model.addAttribute("repairingCount", baoHanhService.countByStatus(BaoHanh.TRANG_THAI_DANG_SUA));
        model.addAttribute("doneCount", baoHanhService.countByStatus(BaoHanh.TRANG_THAI_DA_XONG));
        model.addAttribute("returnedCount", baoHanhService.countByStatus(BaoHanh.TRANG_THAI_DA_TRA));
        return "baohanh";
    }

    @PostMapping("/create")
    public String create(@RequestParam String maHoaDon,
                         @RequestParam(required = false) String sdtKhachHang,
                         @RequestParam String maDienThoai,
                         @RequestParam String lyDoLoi,
                         @RequestParam(required = false) String ghiChuKyThuat,
                         RedirectAttributes redirectAttributes) {
        try {
            BaoHanh bh = baoHanhService.tiepNhan(maHoaDon, sdtKhachHang, maDienThoai, lyDoLoi, ghiChuKyThuat);
            redirectAttributes.addFlashAttribute("success",
                    "Đã tiếp nhận phiếu bảo hành " + bh.getMaPhieuBH() + " cho hóa đơn " + bh.getMaHoaDon());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể tiếp nhận bảo hành: " + e.getMessage());
        }
        return "redirect:/baohanh";
    }

    @PostMapping("/status")
    public String updateStatus(@RequestParam String maPhieuBH,
                               @RequestParam String trangThai,
                               @RequestParam(required = false) String ghiChuKyThuat,
                               RedirectAttributes redirectAttributes) {
        try {
            baoHanhService.updateTrangThai(maPhieuBH, trangThai, ghiChuKyThuat);
            redirectAttributes.addFlashAttribute("success",
                    "Đã cập nhật trạng thái phiếu " + maPhieuBH + " thành: " + trangThai);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cập nhật thất bại: " + e.getMessage());
        }
        return "redirect:/baohanh";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String maPhieuBH, RedirectAttributes redirectAttributes) {
        if (baoHanhService.delete(maPhieuBH)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa phiếu bảo hành " + maPhieuBH);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy phiếu bảo hành " + maPhieuBH);
        }
        return "redirect:/baohanh";
    }
}
