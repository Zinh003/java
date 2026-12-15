package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class NhanVienThuKho extends NhanVien implements Serializable {
    private static final long serialVersionUID = 5782454710273205163L;

    public NhanVienThuKho() {
        super();
    }

    public NhanVienThuKho(String id, String hoTen, String diaChi, String SDT,
                          String ngaySinh, String gioiTinh, String CMND, String password, int mucLuong) {
        super(id, hoTen, diaChi, SDT, ngaySinh, gioiTinh, CMND, password, mucLuong);
    }

    @Override
    public String getVaiTro() {
        return "Thu kho";
    }
}
