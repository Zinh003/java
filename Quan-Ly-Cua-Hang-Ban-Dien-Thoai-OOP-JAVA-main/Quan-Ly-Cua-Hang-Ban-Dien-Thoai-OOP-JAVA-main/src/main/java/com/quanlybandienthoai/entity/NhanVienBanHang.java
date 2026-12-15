package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class NhanVienBanHang extends NhanVien implements Serializable {
    private static final long serialVersionUID = 8752970674511597474L;

    public NhanVienBanHang() {
        super();
    }

    public NhanVienBanHang(String id, String hoTen, String diaChi, String SDT,
                           String ngaySinh, String gioiTinh, String CMND, String password, int mucLuong) {
        super(id, hoTen, diaChi, SDT, ngaySinh, gioiTinh, CMND, password, mucLuong);
    }

    @Override
    public String getVaiTro() {
        return "Ban hang";
    }
}
