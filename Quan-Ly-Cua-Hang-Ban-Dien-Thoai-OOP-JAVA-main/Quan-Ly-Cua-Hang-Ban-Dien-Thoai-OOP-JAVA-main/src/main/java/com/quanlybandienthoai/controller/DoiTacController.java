package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.service.NhaCungCapService;
import com.quanlybandienthoai.service.NhaSXService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/doitac")
public class DoiTacController {

    private final NhaSXService nhaSXService;
    private final NhaCungCapService nhaCungCapService;

    public DoiTacController(NhaSXService nhaSXService, NhaCungCapService nhaCungCapService) {
        this.nhaSXService = nhaSXService;
        this.nhaCungCapService = nhaCungCapService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "nsx") String tab,
                       @RequestParam(required = false) String keyword,
                       Model model) {
        model.addAttribute("activePage", "doitac");
        model.addAttribute("tab", tab);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("nsxList", nhaSXService.search("nsx".equals(tab) ? keyword : null));
        model.addAttribute("nccList", nhaCungCapService.search("ncc".equals(tab) ? keyword : null));
        return "doitac";
    }

    @PostMapping("/nsx/add")
    public String addNSX(@RequestParam String tenNSX,
                         @RequestParam String sdtNSX,
                         @RequestParam String diachiNSX,
                         @RequestParam String emailNSX,
                         RedirectAttributes redirectAttributes) {
        var nsx = nhaSXService.add(tenNSX, sdtNSX, diachiNSX, emailNSX);
        redirectAttributes.addFlashAttribute("success", "Đã thêm nhà sản xuất " + nsx.getTenNSX());
        return "redirect:/doitac?tab=nsx";
    }

    @PostMapping("/nsx/update")
    public String updateNSX(@RequestParam String maNSX,
                            @RequestParam String tenNSX,
                            @RequestParam String sdtNSX,
                            @RequestParam String diachiNSX,
                            @RequestParam String emailNSX,
                            RedirectAttributes redirectAttributes) {
        try {
            nhaSXService.update(maNSX, tenNSX, sdtNSX, diachiNSX, emailNSX);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật NSX " + maNSX);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/doitac?tab=nsx";
    }

    @PostMapping("/nsx/delete")
    public String deleteNSX(@RequestParam String maNSX, RedirectAttributes redirectAttributes) {
        if (nhaSXService.delete(maNSX)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa NSX " + maNSX);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy NSX " + maNSX);
        }
        return "redirect:/doitac?tab=nsx";
    }

    @PostMapping("/ncc/add")
    public String addNCC(@RequestParam String ten,
                         @RequestParam String diaChi,
                         @RequestParam String sdt,
                         @RequestParam String email,
                         RedirectAttributes redirectAttributes) {
        var ncc = nhaCungCapService.add(ten, diaChi, sdt, email);
        redirectAttributes.addFlashAttribute("success", "Đã thêm nhà cung cấp " + ncc.getTen());
        return "redirect:/doitac?tab=ncc";
    }

    @PostMapping("/ncc/update")
    public String updateNCC(@RequestParam String maNCC,
                            @RequestParam String ten,
                            @RequestParam String diaChi,
                            @RequestParam String sdt,
                            @RequestParam String email,
                            RedirectAttributes redirectAttributes) {
        try {
            nhaCungCapService.update(maNCC, ten, diaChi, sdt, email);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật nhà cung cấp " + maNCC);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/doitac?tab=ncc";
    }

    @PostMapping("/ncc/delete")
    public String deleteNCC(@RequestParam String maNCC, RedirectAttributes redirectAttributes) {
        if (nhaCungCapService.delete(maNCC)) {
            redirectAttributes.addFlashAttribute("success", "Đã xóa nhà cung cấp " + maNCC);
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy nhà cung cấp " + maNCC);
        }
        return "redirect:/doitac?tab=ncc";
    }
}
