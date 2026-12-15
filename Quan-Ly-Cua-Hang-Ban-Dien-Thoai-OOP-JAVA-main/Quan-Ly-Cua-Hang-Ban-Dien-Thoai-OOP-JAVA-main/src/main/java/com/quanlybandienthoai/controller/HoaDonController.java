package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.ChiTietHoaDon;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.entity.KhachHang;
import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.service.DienThoaiService;
import com.quanlybandienthoai.service.HoaDonService;
import com.quanlybandienthoai.service.KhuyenMaiService;
import com.quanlybandienthoai.service.NguoiService;
import com.quanlybandienthoai.service.ThuCuService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/hoadon")
public class HoaDonController {

    private final HoaDonService hoaDonService;
    private final DienThoaiService dienThoaiService;
    private final NguoiService nguoiService;
    private final KhuyenMaiService khuyenMaiService;
    private final ThuCuService thuCuService;

    public HoaDonController(HoaDonService hoaDonService,
                            DienThoaiService dienThoaiService,
                            NguoiService nguoiService,
                            KhuyenMaiService khuyenMaiService,
                            ThuCuService thuCuService) {
        this.hoaDonService = hoaDonService;
        this.dienThoaiService = dienThoaiService;
        this.nguoiService = nguoiService;
        this.khuyenMaiService = khuyenMaiService;
        this.thuCuService = thuCuService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String tinhTrang,
                       HttpSession session,
                       Model model) {
        List<HoaDon> invoices = hoaDonService.search(keyword, tinhTrang);
        Nguoi current = resolveUser(session);
        if (current instanceof KhachHang) {
            invoices = invoices.stream()
                    .filter(hd -> current.getId().equals(hd.getMakh()))
                    .collect(java.util.stream.Collectors.toCollection(ArrayList::new));
        }
        Collections.reverse(invoices);

        model.addAttribute("activePage", "hoadon");
        model.addAttribute("invoices", invoices);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("tinhTrang", tinhTrang == null ? "" : tinhTrang);
        model.addAttribute("customers", current instanceof KhachHang
                ? List.of((KhachHang) current)
                : nguoiService.findAllKhachHang());
        model.addAttribute("salesStaff", nguoiService.findNhanVienByRole("NhanVienBanHang"));
        model.addAttribute("phones", dienThoaiService.findAll());
        model.addAttribute("activePromos", khuyenMaiService.findActive());
        model.addAttribute("availableTradeIns", thuCuService.findAvailableForTradeIn());
        model.addAttribute("completedRevenue", hoaDonService.getTotalRevenueCompleted());
        return "hoadon";
    }

    @GetMapping("/{mahd}")
    public String detail(@PathVariable String mahd, HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        HoaDon hoaDon = hoaDonService.findById(mahd);
        if (hoaDon == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy hóa đơn " + mahd);
            return "redirect:/hoadon";
        }
        Nguoi current = resolveUser(session);
        if (current instanceof KhachHang && !current.getId().equals(hoaDon.getMakh())) {
            redirectAttributes.addFlashAttribute("error", "Bạn không có quyền xem hóa đơn của khách hàng khác.");
            return "redirect:/hoadon";
        }
        Map<String, String> phoneNames = new HashMap<>();
        for (DienThoai dt : dienThoaiService.findAll()) {
            phoneNames.put(dt.getMaDienThoai(), dt.getTenDienThoai());
        }
        Nguoi kh = nguoiService.findById(hoaDon.getMakh());
        Nguoi nv = nguoiService.findById(hoaDon.getManv());

        model.addAttribute("activePage", "hoadon");
        model.addAttribute("hoaDon", hoaDon);
        model.addAttribute("phoneNames", phoneNames);
        model.addAttribute("khachHang", kh);
        model.addAttribute("nhanVien", nv);
        model.addAttribute("salesStaff", nguoiService.findNhanVienByRole("NhanVienBanHang"));
        return "hoadon-detail";
    }

    @PostMapping("/create")
    public String create(@RequestParam String makh,
                         @RequestParam(required = false) String manv,
                         @RequestParam(required = false) String maGiamGia,
                         @RequestParam(required = false) String maThuCu,
                         @RequestParam(defaultValue = "Tiền mặt") String hinhThucThanhToan,
                         @RequestParam(required = false) Integer phanTramTraTruoc,
                         @RequestParam(required = false) Integer kyHanTraGop,
                         @RequestParam("maDienThoai") List<String> maDienThoais,
                         @RequestParam("soLuong") List<Integer> soLuongs,
                         RedirectAttributes redirectAttributes) {
        try {
            List<ChiTietHoaDon> items = new ArrayList<>();
            int count = Math.min(maDienThoais.size(), soLuongs.size());
            for (int i = 0; i < count; i++) {
                String ma = maDienThoais.get(i);
                Integer sl = soLuongs.get(i);
                if (ma != null && !ma.isBlank() && sl != null && sl > 0) {
                    items.add(new ChiTietHoaDon(ma, sl, 0));
                }
            }
            HoaDon hd = hoaDonService.createHoaDon(
                    makh, manv, items, maGiamGia, maThuCu,
                    hinhThucThanhToan, phanTramTraTruoc, kyHanTraGop);
            redirectAttributes.addFlashAttribute("success", "Đã tạo hóa đơn " + hd.getMahd() + " thành công!");
            return "redirect:/hoadon/" + hd.getMahd();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Tạo hóa đơn thất bại: " + e.getMessage());
            return "redirect:/hoadon";
        }
    }

    @PostMapping("/{mahd}/payment")
    public String updatePayment(@PathVariable String mahd,
                                @RequestParam String hinhThucThanhToan,
                                @RequestParam(required = false) Integer phanTramTraTruoc,
                                @RequestParam(required = false) Integer kyHanTraGop,
                                RedirectAttributes redirectAttributes) {
        try {
            hoaDonService.updatePaymentMethod(mahd, hinhThucThanhToan, phanTramTraTruoc, kyHanTraGop);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật hình thức thanh toán: " + hinhThucThanhToan);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/hoadon/" + mahd;
    }

    @PostMapping("/{mahd}/confirm")
    public String confirm(@PathVariable String mahd,
                          @RequestParam(required = false) String manv,
                          HttpSession session,
                          RedirectAttributes redirectAttributes) {
        try {
            String staffId = (manv != null && !manv.isBlank()) ? manv : resolveStaffId(session);
            hoaDonService.confirmHoaDon(mahd, staffId);
            redirectAttributes.addFlashAttribute("success", "Đã xác nhận hóa đơn " + mahd + " và tạo phiếu xuất kho!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/hoadon/" + mahd;
    }

    @PostMapping("/{mahd}/receive")
    public String markReceived(@PathVariable String mahd, RedirectAttributes redirectAttributes) {
        try {
            hoaDonService.markReceived(mahd);
            redirectAttributes.addFlashAttribute("success", "Hóa đơn " + mahd + " đã chuyển sang trạng thái Đã nhận hàng!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/hoadon/" + mahd;
    }

    @PostMapping("/{mahd}/item/update")
    public String updateItem(@PathVariable String mahd,
                             @RequestParam String maDienThoai,
                             @RequestParam int soLuong,
                             RedirectAttributes redirectAttributes) {
        try {
            hoaDonService.updateItemQuantity(mahd, maDienThoai, soLuong);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật số lượng cho " + maDienThoai);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/hoadon/" + mahd;
    }

    @PostMapping("/{mahd}/item/delete")
    public String deleteItem(@PathVariable String mahd,
                             @RequestParam String maDienThoai,
                             RedirectAttributes redirectAttributes) {
        try {
            hoaDonService.removeItem(mahd, maDienThoai);
            redirectAttributes.addFlashAttribute("success", "Đã xóa sản phẩm " + maDienThoai + " khỏi hóa đơn");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/hoadon/" + mahd;
    }

    @PostMapping("/delete")
    public String delete(@RequestParam String mahd, RedirectAttributes redirectAttributes) {
        if (hoaDonService.delete(mahd)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa hóa đơn " + mahd);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy hóa đơn " + mahd);
        }
        return "redirect:/hoadon";
    }

    private String resolveStaffId(HttpSession session) {
        Object uid = session.getAttribute(GlobalModelAdvice.SESSION_USER_ID);
        if (uid instanceof String id) {
            return id;
        }
        return "nam";
    }

    private Nguoi resolveUser(HttpSession session) {
        Object uid = session.getAttribute(GlobalModelAdvice.SESSION_USER_ID);
        if (uid instanceof String id) {
            return nguoiService.findById(id);
        }
        return null;
    }
}
