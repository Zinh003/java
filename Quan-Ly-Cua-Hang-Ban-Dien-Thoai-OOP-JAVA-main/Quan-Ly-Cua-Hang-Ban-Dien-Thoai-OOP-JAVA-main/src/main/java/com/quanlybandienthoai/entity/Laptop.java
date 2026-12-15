package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class Laptop extends DienThoai implements Serializable {
    private static final long serialVersionUID = 1L;

    private String thuongHieu;

    public Laptop() {
        super();
        this.loaiSanPham = LOAI_LAPTOP;
        this.heDieuHanh = "Windows 11";
    }

    public Laptop(String maDienThoai, String tenDienThoai, String thuongHieu, String maNSX, String color,
                  int giathanh, String theHe, String maNhaCungCap, int soLuong,
                  String heDieuHanh, String imageUrl, String cauHinh) {
        super(maDienThoai, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
        this.thuongHieu = thuongHieu;
        this.loaiSanPham = LOAI_LAPTOP;
        this.heDieuHanh = (heDieuHanh != null && !heDieuHanh.isBlank()) ? heDieuHanh : "Windows 11";
        this.imageUrl = imageUrl;
        this.cauHinh = cauHinh;
    }

    @Override
    public String getLoaiHang() {
        return (thuongHieu != null && !thuongHieu.isBlank()) ? thuongHieu : "Laptop";
    }

    public String getThuongHieu() {
        return thuongHieu;
    }

    public void setThuongHieu(String thuongHieu) {
        this.thuongHieu = thuongHieu;
    }
}
