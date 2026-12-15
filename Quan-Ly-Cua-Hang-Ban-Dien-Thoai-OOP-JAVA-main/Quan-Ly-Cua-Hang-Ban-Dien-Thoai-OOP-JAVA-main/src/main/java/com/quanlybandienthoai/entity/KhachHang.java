package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class KhachHang extends Nguoi implements Serializable {
    private static final long serialVersionUID = 3070092775258662827L;

    public KhachHang() {
        super();
    }

    public KhachHang(String id, String hoTen, String diaChi, String SDT, String ngaySinh,
                     String gioiTinh, String CMND, String password) {
        super(id, hoTen, diaChi, SDT, ngaySinh, gioiTinh, CMND, password);
    }

    @Override
    public String getVaiTro() {
        return "Khach hang";
    }
}
