package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class QuanLy extends NhanVien implements Serializable {
    private static final long serialVersionUID = -6628153107910797379L;

    public QuanLy() {
        super();
    }

    public QuanLy(String id, String hoTen, String diaChi, String SDT, String ngaySinh,
                  String gioiTinh, String CMND, String password, int mucLuong) {
        super(id, hoTen, diaChi, SDT, ngaySinh, gioiTinh, CMND, password, mucLuong);
    }

    @Override
    public String getVaiTro() {
        return "Quan ly";
    }
}
