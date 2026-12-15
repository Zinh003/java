package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class Apple extends DienThoai implements Serializable {
    private static final long serialVersionUID = -6684602167639108122L;

    public Apple() {
        super();
        this.heDieuHanh = "IOS";
        this.loaiSanPham = LOAI_DIEN_THOAI;
    }

    public Apple(String maDienThoai, String tenDienThoai, String maNSX, String color,
                 int giathanh, String theHe, String maNhaCungCap, int soLuong) {
        super(maDienThoai, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
        this.heDieuHanh = "IOS";
        this.loaiSanPham = LOAI_DIEN_THOAI;
    }
}
