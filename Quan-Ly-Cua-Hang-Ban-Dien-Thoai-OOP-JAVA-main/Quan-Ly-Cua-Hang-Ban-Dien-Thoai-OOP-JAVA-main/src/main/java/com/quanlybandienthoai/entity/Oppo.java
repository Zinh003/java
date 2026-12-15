package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class Oppo extends DienThoai implements Serializable {
    private static final long serialVersionUID = -7366535767157933602L;

    public Oppo() {
        super();
        this.heDieuHanh = "ANDROID";
        this.loaiSanPham = LOAI_DIEN_THOAI;
    }

    public Oppo(String maDienThoai, String tenDienThoai, String maNSX, String color,
                int giathanh, String theHe, String maNhaCungCap, int soLuong) {
        super(maDienThoai, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
        this.heDieuHanh = "ANDROID";
        this.loaiSanPham = LOAI_DIEN_THOAI;
    }
}
