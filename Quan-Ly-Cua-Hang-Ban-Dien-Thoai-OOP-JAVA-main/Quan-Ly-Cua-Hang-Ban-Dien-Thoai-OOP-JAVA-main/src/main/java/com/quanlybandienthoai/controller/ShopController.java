package com.quanlybandienthoai.controller;

import com.quanlybandienthoai.entity.ChiTietHoaDon;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.entity.KhachHang;
import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.service.DienThoaiService;
import com.quanlybandienthoai.service.HoaDonService;
import com.quanlybandienthoai.service.NguoiService;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/shop")
public class ShopController {

    public static final String SESSION_CART = "SHOPPING_CART";

    private final DienThoaiService dienThoaiService;
    private final HoaDonService hoaDonService;
    private final NguoiService nguoiService;

    public ShopController(DienThoaiService dienThoaiService,
                          HoaDonService hoaDonService,
                          NguoiService nguoiService) {
        this.dienThoaiService = dienThoaiService;
        this.hoaDonService = hoaDonService;
        this.nguoiService = nguoiService;
    }

    @GetMapping
    public String catalog(@RequestParam(required = false) String keyword,
                          @RequestParam(required = false) String loaiSanPham,
                          @RequestParam(required = false) String loaiHang,
                          HttpSession session,
                          Model model) {
        Map<String, Integer> cart = getCart(session);
        model.addAttribute("activePage", "shop");
        model.addAttribute("phones", dienThoaiService.search(keyword, loaiSanPham, loaiHang));
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("loaiSanPham", loaiSanPham == null ? "" : loaiSanPham);
        model.addAttribute("loaiHang", loaiHang == null ? "" : loaiHang);
        model.addAttribute("brands", dienThoaiService.findAllBrands());
        model.addAttribute("cartCount", cart.values().stream().mapToInt(Integer::intValue).sum());
        return "shop";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam String maDienThoai,
                            @RequestParam(defaultValue = "1") int soLuong,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        DienThoai dt = dienThoaiService.findById(maDienThoai);
        if (dt == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy sản phẩm.");
            return "redirect:/shop";
        }
        int qtyToAdd = Math.max(1, soLuong);
        Map<String, Integer> cart = getCart(session);
        int currentQty = cart.getOrDefault(maDienThoai, 0);
        if (currentQty + qtyToAdd > dt.getSoLuong()) {
            redirectAttributes.addFlashAttribute("error",
                    "Sản phẩm " + dt.getTenDienThoai() + " chỉ còn " + dt.getSoLuong() + " máy trong kho.");
            return "redirect:/shop";
        }
        cart.put(maDienThoai, currentQty + qtyToAdd);
        redirectAttributes.addFlashAttribute("success",
                "Đã thêm " + dt.getTenDienThoai() + " vào giỏ hàng.");
        return "redirect:/shop";
    }

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        Map<String, Integer> cart = getCart(session);
        List<CartViewItem> items = new ArrayList<>();
        int totalAmount = 0;
        int totalQty = 0;

        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            DienThoai dt = dienThoaiService.findById(entry.getKey());
            if (dt != null && entry.getValue() > 0) {
                int lineTotal = dt.getGiathanh() * entry.getValue();
                items.add(new CartViewItem(dt, entry.getValue(), lineTotal));
                totalAmount += lineTotal;
                totalQty += entry.getValue();
            }
        }

        Nguoi currentUser = resolveCurrentUser(session);
        model.addAttribute("activePage", "shop");
        model.addAttribute("cartItems", items);
        model.addAttribute("cartCount", totalQty);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("defaultName", currentUser != null ? currentUser.getHoTen() : "");
        model.addAttribute("defaultPhone", currentUser != null ? currentUser.getSDT() : "");
        model.addAttribute("defaultAddress", currentUser != null ? currentUser.getDiaChi() : "");
        return "shop-cart";
    }

    @PostMapping("/cart/update")
    public String updateCart(@RequestParam String maDienThoai,
                             @RequestParam int soLuong,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        Map<String, Integer> cart = getCart(session);
        if (soLuong <= 0) {
            cart.remove(maDienThoai);
            redirectAttributes.addFlashAttribute("success", "Đã xóa sản phẩm khỏi giỏ hàng.");
            return "redirect:/shop/cart";
        }
        DienThoai dt = dienThoaiService.findById(maDienThoai);
        if (dt == null) {
            cart.remove(maDienThoai);
            return "redirect:/shop/cart";
        }
        if (soLuong > dt.getSoLuong()) {
            cart.put(maDienThoai, Math.max(1, dt.getSoLuong()));
            redirectAttributes.addFlashAttribute("error",
                    dt.getTenDienThoai() + " chỉ còn tối đa " + dt.getSoLuong() + " máy.");
        } else {
            cart.put(maDienThoai, soLuong);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật số lượng trong giỏ.");
        }
        return "redirect:/shop/cart";
    }

    @PostMapping("/cart/remove")
    public String removeFromCart(@RequestParam String maDienThoai,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        getCart(session).remove(maDienThoai);
        redirectAttributes.addFlashAttribute("success", "Đã xóa sản phẩm khỏi giỏ hàng.");
        return "redirect:/shop/cart";
    }

    @PostMapping("/cart/checkout")
    public String checkout(@RequestParam String hoTen,
                           @RequestParam String sdt,
                           @RequestParam String diaChi,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        Map<String, Integer> cart = getCart(session);
        if (cart.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Giỏ hàng đang trống, vui lòng chọn sản phẩm.");
            return "redirect:/shop/cart";
        }
        try {
            List<ChiTietHoaDon> items = new ArrayList<>();
            for (Map.Entry<String, Integer> entry : cart.entrySet()) {
                if (entry.getValue() != null && entry.getValue() > 0) {
                    items.add(new ChiTietHoaDon(entry.getKey(), entry.getValue(), 0));
                }
            }
            String customerId = resolveOrCreateCustomerId(hoTen.trim(), sdt.trim(), diaChi.trim(), session);
            HoaDon created = hoaDonService.createHoaDon(customerId, "", items);
            cart.clear();
            redirectAttributes.addFlashAttribute("success",
                    "Đặt hàng thành công! Mã hóa đơn của bạn là " + created.getMahd() + " (Chờ xác nhận).");
            return "redirect:/shop/order-success/" + created.getMahd();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Đặt hàng thất bại: " + e.getMessage());
            return "redirect:/shop/cart";
        }
    }

    @GetMapping("/order-success/{mahd}")
    public String orderSuccess(@PathVariable String mahd, Model model, RedirectAttributes redirectAttributes) {
        HoaDon hd = hoaDonService.findById(mahd);
        if (hd == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy đơn hàng " + mahd);
            return "redirect:/shop";
        }
        model.addAttribute("activePage", "shop");
        model.addAttribute("hoaDon", hd);
        model.addAttribute("khachHang", nguoiService.findById(hd.getMakh()));
        model.addAttribute("cartCount", 0);
        return "shop-success";
    }

    @SuppressWarnings("unchecked")
    private Map<String, Integer> getCart(HttpSession session) {
        Object obj = session.getAttribute(SESSION_CART);
        if (obj instanceof Map<?, ?> map) {
            return (Map<String, Integer>) map;
        }
        Map<String, Integer> cart = new LinkedHashMap<>();
        session.setAttribute(SESSION_CART, cart);
        return cart;
    }

    private Nguoi resolveCurrentUser(HttpSession session) {
        Object uid = session.getAttribute(GlobalModelAdvice.SESSION_USER_ID);
        if (uid instanceof String id) {
            return nguoiService.findById(id);
        }
        return null;
    }

    private String resolveOrCreateCustomerId(String hoTen, String sdt, String diaChi, HttpSession session) {
        Nguoi current = resolveCurrentUser(session);
        if (current instanceof KhachHang) {
            return current.getId();
        }
        KhachHang existingByPhone = nguoiService.findAllKhachHang().stream()
                .filter(kh -> sdt.equals(kh.getSDT()))
                .findFirst()
                .orElse(null);
        if (existingByPhone != null) {
            return existingByPhone.getId();
        }
        String newId = "KH" + (System.currentTimeMillis() % 1000000);
        while (nguoiService.findById(newId) != null) {
            newId = "KH" + ((System.currentTimeMillis() + 17) % 1000000);
        }
        nguoiService.createKhachHang(newId, hoTen, diaChi, sdt, "01/01/2000", "Khac", "000000000", "123");
        return newId;
    }

    public static class CartViewItem {
        private final DienThoai dienThoai;
        private final int soLuong;
        private final int thanhTien;

        public CartViewItem(DienThoai dienThoai, int soLuong, int thanhTien) {
            this.dienThoai = dienThoai;
            this.soLuong = soLuong;
            this.thanhTien = thanhTien;
        }

        public DienThoai getDienThoai() {
            return dienThoai;
        }

        public int getSoLuong() {
            return soLuong;
        }

        public int getThanhTien() {
            return thanhTien;
        }
    }
}
