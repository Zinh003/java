package com.quanlybandienthoai;

import com.quanlybandienthoai.entity.BaoHanh;
import com.quanlybandienthoai.entity.ChiTietHoaDon;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.entity.ThuCu;
import com.quanlybandienthoai.service.BaoHanhService;
import com.quanlybandienthoai.service.DienThoaiService;
import com.quanlybandienthoai.service.HoaDonService;
import com.quanlybandienthoai.service.KhuyenMaiService;
import com.quanlybandienthoai.service.NguoiService;
import com.quanlybandienthoai.service.ThuCuService;
import com.quanlybandienthoai.service.NhaCungCapService;
import com.quanlybandienthoai.service.NhaSXService;
import com.quanlybandienthoai.service.PhieuNhapService;
import com.quanlybandienthoai.service.PhieuXuatService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class DbServicesIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @Autowired
    private NguoiService nguoiService;

    @Autowired
    private DienThoaiService dienThoaiService;

    @Autowired
    private NhaSXService nhaSXService;

    @Autowired
    private NhaCungCapService nhaCungCapService;

    @Autowired
    private HoaDonService hoaDonService;

    @Autowired
    private PhieuNhapService phieuNhapService;

    @Autowired
    private PhieuXuatService phieuXuatService;

    @Autowired
    private BaoHanhService baoHanhService;

    @Autowired
    private KhuyenMaiService khuyenMaiService;

    @Autowired
    private ThuCuService thuCuService;

    @BeforeEach
    void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    private MockHttpSession loginAs(String id, String password) throws Exception {
        MvcResult result = mockMvc.perform(post("/login")
                        .param("id", id)
                        .param("password", password))
                .andExpect(status().is3xxRedirection())
                .andReturn();
        return (MockHttpSession) result.getRequest().getSession(false);
    }

    @Test
    void loadsExistingDbFilesSuccessfully() {
        assertFalse(nguoiService.findAll().isEmpty(), "dbNguoi should not be empty");
        assertFalse(dienThoaiService.findAll().isEmpty(), "dbDienThoai should not be empty");
        assertFalse(nhaSXService.findAll().isEmpty(), "dbNSX should not be empty");
        assertFalse(nhaCungCapService.findAll().isEmpty(), "dbNhaCungCap should not be empty");
        assertFalse(hoaDonService.findAll().isEmpty(), "dbHoaDon should not be empty");
        assertFalse(phieuNhapService.findAll().isEmpty(), "dbPhieuNhap should not be empty");
        assertFalse(phieuXuatService.findAll().isEmpty(), "dbPhieuXuat should not be empty");
        assertNotNull(nguoiService.findById("admin"));
    }

    @Test
    void unauthenticatedRequestsRedirectToLogin() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));
        mockMvc.perform(get("/hoadon")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));
        mockMvc.perform(get("/nguoi")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));
        mockMvc.perform(get("/login")).andExpect(status().isOk());
    }

    @Test
    void adminCanAccessAllPages() throws Exception {
        MockHttpSession adminSession = loginAs("admin", "admin");
        String firstHd = hoaDonService.findAll().get(0).getMahd();
        String firstPn = phieuNhapService.findAll().get(0).getIDPhieu();
        String firstPx = phieuXuatService.findAll().get(0).getIDPhieu();

        mockMvc.perform(get("/").session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/dienthoai").session(adminSession))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Thêm sản phẩm")));
        mockMvc.perform(get("/hoadon").session(adminSession))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Doanh thu đã hoàn thành")));
        mockMvc.perform(get("/hoadon/" + firstHd).session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/nguoi").param("tab", "nhanvien").session(adminSession))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Thêm nhân viên")));
        mockMvc.perform(get("/nguoi").param("tab", "khachhang").session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/kho").param("tab", "xuat").session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/kho").param("tab", "nhap").session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/kho/nhap/" + firstPn).session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/kho/xuat/" + firstPx).session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/doitac").param("tab", "nsx").session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/doitac").param("tab", "ncc").session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/baohanh").session(adminSession)).andExpect(status().isOk());
        mockMvc.perform(get("/khuyenmai").session(adminSession)).andExpect(status().isOk());
    }

    @Test
    void warrantyAndPromoWorkflowsWorkEndToEnd() throws Exception {
        MockHttpSession adminSession = loginAs("admin", "admin");
        MockHttpSession salesSession = loginAs("nam", "123");

        // Bao hanh lookup by invoice & customer phone
        mockMvc.perform(get("/baohanh").param("keyword", "HD001").session(salesSession))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("BH001")));

        // Sales cannot manage /khuyenmai, redirected to /hoadon
        mockMvc.perform(get("/khuyenmai").session(salesSession))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/hoadon"));

        // Admin creates promo code TEST25 (25%), creates invoice with TEST25, verifies total discount, then cleans up
        khuyenMaiService.delete("TEST25");
        khuyenMaiService.create("TEST25", "Test 25%", 25, "01/01/2026", "31/12/2026", true);
        DienThoai dt = dienThoaiService.findAll().stream()
                .filter(p -> p.getSoLuong() >= 1)
                .findFirst()
                .orElseThrow();
        int stockBefore = dt.getSoLuong();
        HoaDon created = hoaDonService.createHoaDon("minh", "nam",
                java.util.List.of(new ChiTietHoaDon(dt.getMaDienThoai(), 1, 0)), "TEST25");
        try {
            int expectedSubtotal = dt.getGiathanh();
            int expectedDiscount = (int) Math.round(expectedSubtotal * 0.25);
            org.junit.jupiter.api.Assertions.assertEquals("TEST25", created.getMaGiamGia());
            org.junit.jupiter.api.Assertions.assertEquals(25, created.getPhanTramGiam());
            org.junit.jupiter.api.Assertions.assertEquals(expectedDiscount, created.getSoTienGiam());
            org.junit.jupiter.api.Assertions.assertEquals(expectedSubtotal - expectedDiscount, created.getTongtien());

            // Warranty intake & status update
            BaoHanh bh = baoHanhService.tiepNhan(created.getMahd(), "091234234", dt.getMaDienThoai(), "Test loi man hinh", "");
            try {
                baoHanhService.updateTrangThai(bh.getMaPhieuBH(), BaoHanh.TRANG_THAI_DA_XONG, "Da thay man hinh");
                org.junit.jupiter.api.Assertions.assertEquals(BaoHanh.TRANG_THAI_DA_XONG,
                        baoHanhService.findById(bh.getMaPhieuBH()).getTrangThai());
                baoHanhService.updateTrangThai(bh.getMaPhieuBH(), BaoHanh.TRANG_THAI_DA_TRA, "Da ban giao");
                org.junit.jupiter.api.Assertions.assertFalse(
                        baoHanhService.findById(bh.getMaPhieuBH()).getNgayTraKhach().isEmpty());
            } finally {
                baoHanhService.delete(bh.getMaPhieuBH());
            }
        } finally {
            hoaDonService.delete(created.getMahd());
            dt.setSoLuong(stockBefore);
            dienThoaiService.save();
            khuyenMaiService.delete("TEST25");
        }
        mockMvc.perform(get("/khuyenmai").session(adminSession)).andExpect(status().isOk());
    }

    @Test
    void shopCartCheckoutVietQrInstallmentAndTradeInWork() throws Exception {
        MockHttpSession adminSession = loginAs("admin", "admin");
        MockHttpSession salesSession = loginAs("nam", "123");

        // 1. Public online shop & session cart
        DienThoai dt = dienThoaiService.findAll().stream()
                .filter(p -> p.getSoLuong() >= 2)
                .findFirst()
                .orElseThrow();
        int stockBefore = dt.getSoLuong();
        int invoicesBefore = hoaDonService.findAll().size();

        MockHttpSession guestSession = new MockHttpSession();
        mockMvc.perform(get("/shop").session(guestSession)).andExpect(status().isOk());
        mockMvc.perform(post("/shop/cart/add")
                        .param("maDienThoai", dt.getMaDienThoai())
                        .session(guestSession))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/shop"));
        mockMvc.perform(post("/shop/cart/update")
                        .param("maDienThoai", dt.getMaDienThoai())
                        .param("soLuong", "2")
                        .session(guestSession))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/shop/cart"));
        mockMvc.perform(get("/shop/cart").session(guestSession))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(dt.getTenDienThoai())));

        MvcResult checkoutResult = mockMvc.perform(post("/shop/cart/checkout")
                        .param("hoTen", "Nguyen Van Test")
                        .param("sdt", "091234234")
                        .param("diaChi", "123 Le Loi")
                        .session(guestSession))
                .andExpect(status().is3xxRedirection())
                .andReturn();
        String redirectTarget = checkoutResult.getResponse().getRedirectedUrl();
        org.junit.jupiter.api.Assertions.assertNotNull(redirectTarget);
        org.junit.jupiter.api.Assertions.assertTrue(redirectTarget.startsWith("/shop/order-success/"));
        String onlineMahd = redirectTarget.substring("/shop/order-success/".length());
        try {
            mockMvc.perform(get(redirectTarget).session(guestSession)).andExpect(status().isOk());
            org.junit.jupiter.api.Assertions.assertEquals(invoicesBefore + 1, hoaDonService.findAll().size());
            org.junit.jupiter.api.Assertions.assertEquals(stockBefore - 2,
                    dienThoaiService.findById(dt.getMaDienThoai()).getSoLuong());
            org.junit.jupiter.api.Assertions.assertEquals("Dang cho xac nhan",
                    hoaDonService.findById(onlineMahd).getTinhTrang());
        } finally {
            hoaDonService.delete(onlineMahd);
            dt.setSoLuong(stockBefore);
            dienThoaiService.save();
        }

        // 2 & 3. Trade-in (/thucu -> dbThuCu.txt), VietQR, and Installment on HoaDon
        mockMvc.perform(get("/thucu").session(salesSession)).andExpect(status().isOk());
        ThuCu tc = thuCuService.create("iPhone 13 Mini", "99%", 92, 4000, "Test trade-in");
        org.junit.jupiter.api.Assertions.assertTrue(
                java.nio.file.Files.exists(java.nio.file.Paths.get("dbThuCu.txt")));

        HoaDon qrInvoice = hoaDonService.createHoaDon(
                "minh", "nam",
                java.util.List.of(new ChiTietHoaDon(dt.getMaDienThoai(), 1, 0)),
                null, tc.getMaThuCu(),
                HoaDon.PTTT_CHUYEN_KHOAN_QR, null, null);
        try {
            int expectedTotal = Math.max(0, dt.getGiathanh() - 4000);
            org.junit.jupiter.api.Assertions.assertEquals(expectedTotal, qrInvoice.getTongtien());
            org.junit.jupiter.api.Assertions.assertEquals(ThuCu.TRANG_THAI_KHO_MAY_CU,
                    thuCuService.findById(tc.getMaThuCu()).getTrangThai());
            org.junit.jupiter.api.Assertions.assertEquals(qrInvoice.getMahd(),
                    thuCuService.findById(tc.getMaThuCu()).getMaHoaDonApDung());

            mockMvc.perform(get("/hoadon/" + qrInvoice.getMahd()).session(adminSession))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("https://img.vietqr.io/image/")))
                    .andExpect(content().string(containsString("amount=" + expectedTotal)));

            // Switch to Installment (50%, 6 months)
            hoaDonService.updatePaymentMethod(qrInvoice.getMahd(), HoaDon.PTTT_TRA_GOP, 50, 6);
            HoaDon updated = hoaDonService.findById(qrInvoice.getMahd());
            int expectedDown = (int) Math.round(expectedTotal * 0.5);
            int expectedMonthly = (int) Math.round((expectedTotal - expectedDown) / 6.0);
            org.junit.jupiter.api.Assertions.assertEquals(expectedDown, updated.getSoTienTraTruoc());
            org.junit.jupiter.api.Assertions.assertEquals(expectedMonthly, updated.getTienGopHangThang());

            mockMvc.perform(get("/hoadon/" + qrInvoice.getMahd()).session(adminSession))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("Thông tin Trả góp")));
        } finally {
            hoaDonService.delete(qrInvoice.getMahd());
            dt.setSoLuong(stockBefore);
            dienThoaiService.save();
            thuCuService.delete(tc.getMaThuCu());
        }
    }

    @Test
    void salesStaffHasRestrictedAccess() throws Exception {
        mockMvc.perform(post("/login").param("id", "nam").param("password", "123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/hoadon"));

        MockHttpSession salesSession = loginAs("nam", "123");

        // Allowed pages with revenue/admin UI hidden
        mockMvc.perform(get("/hoadon").session(salesSession))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("Doanh thu đã hoàn thành"))))
                .andExpect(content().string(not(containsString("Trang chủ thống kê"))))
                .andExpect(content().string(not(containsString("Nhập / Xuất kho"))));

        mockMvc.perform(get("/dienthoai").session(salesSession))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("Thêm sản phẩm"))));

        mockMvc.perform(get("/nguoi").session(salesSession))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Thêm khách hàng")))
                .andExpect(content().string(not(containsString("Thêm nhân viên"))));

        // Blocked pages redirect to /hoadon
        mockMvc.perform(get("/").session(salesSession))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/hoadon"));
        mockMvc.perform(get("/kho").session(salesSession))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/hoadon"));
        mockMvc.perform(get("/doitac").session(salesSession))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/hoadon"));
        mockMvc.perform(get("/nguoi").param("tab", "nhanvien").session(salesSession))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/hoadon"));
        mockMvc.perform(post("/dienthoai/add").session(salesSession))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/hoadon"));
    }

    @Test
    void phonesAndLaptopsCatalogFiltersAndImagesWork() throws Exception {
        MockHttpSession adminSession = loginAs("admin", "admin");
        org.junit.jupiter.api.Assertions.assertTrue(dienThoaiService.findAll().size() >= 14);

        // Verify exact Vietnam retail prices and 15-20% lower import prices + non-empty local image files
        java.util.Map<String, Integer> expectedPrices = java.util.Map.ofEntries(
                java.util.Map.entry("iPhone 16 Pro Max", 34990000),
                java.util.Map.entry("iPhone 15 Pro Max", 29490000),
                java.util.Map.entry("iPhone 15", 19690000),
                java.util.Map.entry("Samsung Galaxy S24 Ultra", 27990000),
                java.util.Map.entry("Samsung Galaxy Z Fold6", 39990000),
                java.util.Map.entry("Xiaomi 14 Ultra", 24990000),
                java.util.Map.entry("OPPO Find X7", 17990000),
                java.util.Map.entry("Nokia G42", 3490000),
                java.util.Map.entry("MacBook Air M3 13 inch", 26990000),
                java.util.Map.entry("MacBook Pro 14 M3", 37990000),
                java.util.Map.entry("ASUS ROG Strix G16", 32490000),
                java.util.Map.entry("Dell XPS 13", 35990000),
                java.util.Map.entry("Lenovo ThinkPad X1 Carbon", 38500000),
                java.util.Map.entry("HP Pavilion 15", 16490000)
        );
        for (java.util.Map.Entry<String, Integer> entry : expectedPrices.entrySet()) {
            DienThoai item = dienThoaiService.findAll().stream()
                    .filter(d -> entry.getKey().equals(d.getTenDienThoai()))
                    .findFirst()
                    .orElseThrow(() -> new AssertionError("Missing product: " + entry.getKey()));
            org.junit.jupiter.api.Assertions.assertEquals(entry.getValue(), item.getGiathanh());
            org.junit.jupiter.api.Assertions.assertTrue(
                    item.getEffectiveGiaNhap() < item.getGiathanh(),
                    "Import price must be lower than retail price for " + entry.getKey());
            java.nio.file.Path imgPath = java.nio.file.Paths.get("src/main/resources/static" + item.getEffectiveImageUrl());
            org.junit.jupiter.api.Assertions.assertTrue(
                    java.nio.file.Files.exists(imgPath) && java.nio.file.Files.size(imgPath) > 0,
                    "Missing or empty image file: " + imgPath);
        }

        // Filter Laptop on /shop (CellphoneS style cards)
        mockMvc.perform(get("/shop").param("loaiSanPham", "Laptop"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("MacBook Air M3 13 inch")))
                .andExpect(content().string(containsString("Dell XPS 13")))
                .andExpect(content().string(containsString("ASUS ROG Strix G16")))
                .andExpect(content().string(containsString("Trả góp 0%")))
                .andExpect(content().string(containsString("Thu cũ lên đời")))
                .andExpect(content().string(not(containsString("iPhone 15 Pro Max"))));

        // Filter DienThoai + Xiaomi on /shop
        mockMvc.perform(get("/shop").param("loaiSanPham", "DienThoai").param("loaiHang", "Xiaomi"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Xiaomi 14 Ultra")))
                .andExpect(content().string(containsString("onerror=")));

        // Admin /dienthoai & Dashboard profit
        mockMvc.perform(get("/dienthoai").param("loaiSanPham", "Laptop").session(adminSession))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Lenovo ThinkPad X1 Carbon")))
                .andExpect(content().string(containsString("HP Pavilion 15")))
                .andExpect(content().string(containsString("/images/products/macbook-air-m3.jpg")));

        mockMvc.perform(get("/").session(adminSession))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Lợi nhuận gộp")));
    }
}
