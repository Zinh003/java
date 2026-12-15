package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class Samsung extends DienThoai implements Serializable {
    private static final long serialVersionUID = 1622125951410229420L;

    public Samsung() {
        super();
        this.heDieuHanh = "ANDROID";
        this.loaiSanPham = LOAI_DIEN_THOAI;
    }

    public Samsung(String maDienThoai, String tenDienThoai, String maNSX, String color,
                   int giathanh, String theHe, String maNhaCungCap, int soLuong) {
        super(maDienThoai, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
        this.heDieuHanh = "ANDROID";
        this.loaiSanPham = LOAI_DIEN_THOAI;
    }
}
