package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.service.DienThoaiService;
import com.quanlybandienthoai.service.HoaDonService;
import com.quanlybandienthoai.service.NguoiService;
import com.quanlybandienthoai.service.NhaCungCapService;
import com.quanlybandienthoai.service.NhaSXService;
import com.quanlybandienthoai.service.PhieuNhapService;
import com.quanlybandienthoai.service.PhieuXuatService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Controller
public class HomeController {

    private final DienThoaiService dienThoaiService;
    private final HoaDonService hoaDonService;
    private final NguoiService nguoiService;
    private final PhieuNhapService phieuNhapService;
    private final PhieuXuatService phieuXuatService;
    private final NhaSXService nhaSXService;
    private final NhaCungCapService nhaCungCapService;

    public HomeController(DienThoaiService dienThoaiService,
                          HoaDonService hoaDonService,
                          NguoiService nguoiService,
                          PhieuNhapService phieuNhapService,
                          PhieuXuatService phieuXuatService,
                          NhaSXService nhaSXService,
                          NhaCungCapService nhaCungCapService) {
        this.dienThoaiService = dienThoaiService;
        this.hoaDonService = hoaDonService;
        this.nguoiService = nguoiService;
        this.phieuNhapService = phieuNhapService;
        this.phieuXuatService = phieuXuatService;
        this.nhaSXService = nhaSXService;
        this.nhaCungCapService = nhaCungCapService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        List<DienThoai> allPhones = dienThoaiService.findAll();
        List<HoaDon> allInvoices = hoaDonService.findAll();
        Collections.reverse(allInvoices);

        Map<String, Long> brandRevenue = hoaDonService.getRevenueByBrand();
        long maxBrandRevenue = brandRevenue.values().stream()
                .mapToLong(Long::longValue)
                .max()
                .orElse(1L);
        if (maxBrandRevenue <= 0) {
            maxBrandRevenue = 1L;
        }

        List<DienThoai> lowStockPhones = allPhones.stream()
                .sorted(Comparator.comparingInt(DienThoai::getSoLuong))
                .limit(5)
                .toList();

        model.addAttribute("activePage", "dashboard");
        model.addAttribute("totalPhones", allPhones.size());
        model.addAttribute("totalStock", dienThoaiService.getTotalStock());
        model.addAttribute("totalInvoices", allInvoices.size());
        model.addAttribute("completedRevenue", hoaDonService.getTotalRevenueCompleted());
        model.addAttribute("completedCost", hoaDonService.getTotalCostCompleted());
        model.addAttribute("completedProfit", hoaDonService.getEstimatedProfitCompleted());
        model.addAttribute("totalOrderValue", hoaDonService.getTotalRevenueAllActive());
        model.addAttribute("totalOrderProfit", hoaDonService.getEstimatedProfitAll());
        model.addAttribute("totalCustomers", nguoiService.findAllKhachHang().size());
        model.addAttribute("totalEmployees", nguoiService.findAllNhanVien().size());
        model.addAttribute("totalImports", phieuNhapService.findAll().size());
        model.addAttribute("totalExports", phieuXuatService.findAll().size());
        model.addAttribute("totalNSX", nhaSXService.findAll().size());
        model.addAttribute("totalNCC", nhaCungCapService.findAll().size());
        model.addAttribute("recentInvoices", allInvoices.stream().limit(6).toList());
        model.addAttribute("lowStockPhones", lowStockPhones);
        model.addAttribute("brandRevenue", brandRevenue);
        model.addAttribute("maxBrandRevenue", maxBrandRevenue);
        model.addAttribute("countWaiting", hoaDonService.countByStatus("Dang cho xac nhan"));
        model.addAttribute("countConfirmed", hoaDonService.countByStatus("Da xac nhan"));
        model.addAttribute("countExported", hoaDonService.countByStatus("Da xuat kho"));
        model.addAttribute("countReceived", hoaDonService.countByStatus("Da nhan hang"));
        return "dashboard";
    }
}
