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
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class DbServicesIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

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
    void allWebPagesRenderSuccessfully() throws Exception {
        String firstHd = hoaDonService.findAll().get(0).getMahd();
        String firstPn = phieuNhapService.findAll().get(0).getIDPhieu();
        String firstPx = phieuXuatService.findAll().get(0).getIDPhieu();

        mockMvc.perform(get("/")).andExpect(status().isOk());
        mockMvc.perform(get("/login")).andExpect(status().isOk());
        mockMvc.perform(get("/dienthoai")).andExpect(status().isOk());
        mockMvc.perform(get("/hoadon")).andExpect(status().isOk());
        mockMvc.perform(get("/hoadon/" + firstHd)).andExpect(status().isOk());
        mockMvc.perform(get("/nguoi").param("tab", "nhanvien")).andExpect(status().isOk());
        mockMvc.perform(get("/nguoi").param("tab", "khachhang")).andExpect(status().isOk());
        mockMvc.perform(get("/kho").param("tab", "xuat")).andExpect(status().isOk());
        mockMvc.perform(get("/kho").param("tab", "nhap")).andExpect(status().isOk());
        mockMvc.perform(get("/kho/nhap/" + firstPn)).andExpect(status().isOk());
        mockMvc.perform(get("/kho/xuat/" + firstPx)).andExpect(status().isOk());
        mockMvc.perform(get("/doitac").param("tab", "nsx")).andExpect(status().isOk());
        mockMvc.perform(get("/doitac").param("tab", "ncc")).andExpect(status().isOk());
    }
}
