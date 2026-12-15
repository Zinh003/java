package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.ChiTietPhieu;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.PhieuNhap;
import com.quanlybandienthoai.entity.PhieuXuat;
import com.quanlybandienthoai.service.DienThoaiService;
import com.quanlybandienthoai.service.HoaDonService;
import com.quanlybandienthoai.service.NguoiService;
import com.quanlybandienthoai.service.NhaCungCapService;
import com.quanlybandienthoai.service.PhieuNhapService;
import com.quanlybandienthoai.service.PhieuXuatService;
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
@RequestMapping("/kho")
public class KhoController {

    private final PhieuNhapService phieuNhapService;
    private final PhieuXuatService phieuXuatService;
    private final HoaDonService hoaDonService;
    private final DienThoaiService dienThoaiService;
    private final NhaCungCapService nhaCungCapService;
    private final NguoiService nguoiService;

    public KhoController(PhieuNhapService phieuNhapService,
                         PhieuXuatService phieuXuatService,
                         HoaDonService hoaDonService,
                         DienThoaiService dienThoaiService,
                         NhaCungCapService nhaCungCapService,
                         NguoiService nguoiService) {
        this.phieuNhapService = phieuNhapService;
        this.phieuXuatService = phieuXuatService;
        this.hoaDonService = hoaDonService;
        this.dienThoaiService = dienThoaiService;
        this.nhaCungCapService = nhaCungCapService;
        this.nguoiService = nguoiService;
    }

    @GetMapping
    public String overview(@RequestParam(defaultValue = "xuat") String tab,
                           @RequestParam(required = false) String keyword,
                           Model model) {
        List<PhieuNhap> imports = phieuNhapService.search("nhap".equals(tab) ? keyword : null);
        List<PhieuXuat> exports = phieuXuatService.search("xuat".equals(tab) ? keyword : null);
        Collections.reverse(imports);
        Collections.reverse(exports);

        model.addAttribute("activePage", "kho");
        model.addAttribute("tab", tab);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("imports", imports);
        model.addAttribute("exports", exports);
        model.addAttribute("phones", dienThoaiService.findAll());
        model.addAttribute("nccList", nhaCungCapService.findAll());
        model.addAttribute("thuKhoList", nguoiService.findNhanVienByRole("NhanVienThuKho"));
        model.addAttribute("totalStock", dienThoaiService.getTotalStock());
        return "kho";
    }

    @PostMapping("/nhap/create")
    public String createPhieuNhap(@RequestParam String idNhaCungCap,
                                  @RequestParam(required = false) String idNhanVien,
                                  @RequestParam("maDienThoai") List<String> maDienThoais,
                                  @RequestParam("soLuong") List<Integer> soLuongs,
                                  @RequestParam("donGia") List<Integer> donGias,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        try {
            List<ChiTietPhieu> items = new ArrayList<>();
            int count = Math.min(maDienThoais.size(), soLuongs.size());
            for (int i = 0; i < count; i++) {
                String ma = maDienThoais.get(i);
                Integer sl = soLuongs.get(i);
                Integer dg = (i < donGias.size() && donGias.get(i) != null) ? donGias.get(i) : 0;
                if (ma != null && !ma.isBlank() && sl != null && sl > 0) {
                    items.add(new ChiTietPhieu(ma, sl, dg));
                }
            }
            String nvId = (idNhanVien != null && !idNhanVien.isBlank()) ? idNhanVien : resolveStaffId(session, "vu");
            PhieuNhap pn = phieuNhapService.createPhieuNhap(idNhaCungCap, nvId, items);
            redirectAttributes.addFlashAttribute("success", "Đã lập phiếu nhập " + pn.getIDPhieu() + " và cập nhật tồn kho!");
            return "redirect:/kho/nhap/" + pn.getIDPhieu();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lập phiếu nhập thất bại: " + e.getMessage());
            return "redirect:/kho?tab=nhap";
        }
    }

    @GetMapping("/nhap/{id}")
    public String detailNhap(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        PhieuNhap pn = phieuNhapService.findById(id);
        if (pn == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy phiếu nhập " + id);
            return "redirect:/kho?tab=nhap";
        }
        model.addAttribute("activePage", "kho");
        model.addAttribute("phieuNhap", pn);
        model.addAttribute("phoneNames", buildPhoneNameMap());
        model.addAttribute("nhaCungCap", nhaCungCapService.findById(pn.getIDNhaCungCap()));
        return "phieu-nhap-detail";
    }

    @PostMapping("/nhap/delete")
    public String deleteNhap(@RequestParam String idPhieu, RedirectAttributes redirectAttributes) {
        if (phieuNhapService.delete(idPhieu)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa phiếu nhập " + idPhieu);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy phiếu nhập " + idPhieu);
        }
        return "redirect:/kho?tab=nhap";
    }

    @GetMapping("/xuat/{id}")
    public String detailXuat(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        PhieuXuat px = phieuXuatService.findById(id);
        if (px == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy phiếu xuất " + id);
            return "redirect:/kho?tab=xuat";
        }
        model.addAttribute("activePage", "kho");
        model.addAttribute("phieuXuat", px);
        model.addAttribute("phoneNames", buildPhoneNameMap());
        model.addAttribute("thuKhoList", nguoiService.findNhanVienByRole("NhanVienThuKho"));
        return "phieu-xuat-detail";
    }

    @PostMapping("/xuat/{id}/confirm")
    public String confirmExport(@PathVariable String id,
                                @RequestParam(required = false) String idNhanVienThuKho,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        try {
            String tkId = (idNhanVienThuKho != null && !idNhanVienThuKho.isBlank())
                    ? idNhanVienThuKho
                    : resolveStaffId(session, "vu");
            hoaDonService.confirmExport(id, tkId);
            redirectAttributes.addFlashAttribute("success", "Đã xác nhận xuất kho cho phiếu " + id + "!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/kho/xuat/" + id;
    }

    @PostMapping("/xuat/delete")
    public String deleteXuat(@RequestParam String idPhieu, RedirectAttributes redirectAttributes) {
        if (phieuXuatService.delete(idPhieu)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa phiếu xuất " + idPhieu);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy phiếu xuất " + idPhieu);
        }
        return "redirect:/kho?tab=xuat";
    }

    private Map<String, String> buildPhoneNameMap() {
        Map<String, String> map = new HashMap<>();
        for (DienThoai dt : dienThoaiService.findAll()) {
            map.put(dt.getMaDienThoai(), dt.getTenDienThoai());
        }
        return map;
    }

    private String resolveStaffId(HttpSession session, String fallback) {
        Object uid = session.getAttribute(GlobalModelAdvice.SESSION_USER_ID);
        if (uid instanceof String id) {
            return id;
        }
        return fallback;
    }
}
