package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class Nokia extends DienThoai implements Serializable {
    private static final long serialVersionUID = 2043744495121644217L;

    public Nokia() {
        super();
        this.heDieuHanh = "ANDROID";
        this.loaiSanPham = LOAI_DIEN_THOAI;
    }

    public Nokia(String maDienThoai, String tenDienThoai, String maNSX, String color,
                 int giathanh, String theHe, String maNhaCungCap, int soLuong) {
        super(maDienThoai, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
        this.heDieuHanh = "ANDROID";
        this.loaiSanPham = LOAI_DIEN_THOAI;
    }
}
