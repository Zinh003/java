package com.quanlybandienthoai;

import com.quanlybandienthoai.service.DienThoaiService;
import com.quanlybandienthoai.service.HoaDonService;
import com.quanlybandienthoai.service.NguoiService;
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
                .andExpect(content().string(containsString("Thêm điện thoại")));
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
                .andExpect(content().string(not(containsString("Thêm điện thoại"))));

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
}
