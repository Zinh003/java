package com.quanlybandienthoai.entity;

import java.io.Serializable;
import java.util.Locale;

public abstract class DienThoai implements Serializable {
    private static final long serialVersionUID = -5784044727549410369L;

    public static final String LOAI_DIEN_THOAI = "DienThoai";
    public static final String LOAI_LAPTOP = "Laptop";

    protected String maDienThoai;
    protected String tenDienThoai;
    protected String maNSX;
    protected String color;
    protected int giathanh;
    protected String theHe;
    protected String maNhaCungCap;
    protected String heDieuHanh;
    protected int soLuong;
    protected String imageUrl;
    protected String loaiSanPham;
    protected String cauHinh;
    protected int giaNhap;
    protected int giaNiemYet;

    public DienThoai() {
        this.maDienThoai = null;
        this.tenDienThoai = null;
        this.maNSX = null;
        this.color = null;
        this.giathanh = 0;
        this.theHe = null;
        this.maNhaCungCap = null;
        this.soLuong = 0;
    }

    public DienThoai(String maDienThoai, String tenDienThoai, String maNSX, String color,
                     int giathanh, String theHe, String maNhaCungCap, int soLuong) {
        this.maDienThoai = maDienThoai;
        this.tenDienThoai = tenDienThoai;
        this.maNSX = maNSX;
        this.color = color;
        this.giathanh = giathanh;
        this.theHe = theHe;
        this.maNhaCungCap = maNhaCungCap;
        this.soLuong = soLuong;
    }

    public boolean mua(int soLuongMua) {
        if (soLuongMua <= 0 || soLuongMua > soLuong) {
            return false;
        }
        soLuong -= soLuongMua;
        return true;
    }

    public String getLoaiHang() {
        return getClass().getSimpleName();
    }

    public String getMaDienThoai() {
        return maDienThoai;
    }

    public void setMaDienThoai(String maDienThoai) {
        this.maDienThoai = maDienThoai;
    }

    public String getTenDienThoai() {
        return tenDienThoai;
    }

    public void setTenDienThoai(String tenDienThoai) {
        this.tenDienThoai = tenDienThoai;
    }

    public String getMaNSX() {
        return maNSX;
    }

    public void setMaNSX(String maNSX) {
        this.maNSX = maNSX;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getGiathanh() {
        return giathanh;
    }

    public void setGiathanh(int giathanh) {
        this.giathanh = giathanh;
    }

    public String getTheHe() {
        return theHe;
    }

    public void setTheHe(String theHe) {
        this.theHe = theHe;
    }

    public String getMaNhaCungCap() {
        return maNhaCungCap;
    }

    public void setMaNhaCungCap(String maNhaCungCap) {
        this.maNhaCungCap = maNhaCungCap;
    }

    public String getHeDieuHanh() {
        return heDieuHanh;
    }

    public void setHeDieuHanh(String heDieuHanh) {
        this.heDieuHanh = heDieuHanh;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getLoaiSanPham() {
        return loaiSanPham;
    }

    public void setLoaiSanPham(String loaiSanPham) {
        this.loaiSanPham = loaiSanPham;
    }

    public String getCauHinh() {
        return cauHinh;
    }

    public void setCauHinh(String cauHinh) {
        this.cauHinh = cauHinh;
    }

    public int getGiaNhap() {
        return giaNhap;
    }

    public void setGiaNhap(int giaNhap) {
        this.giaNhap = giaNhap;
    }

    public int getGiaNiemYet() {
        return giaNiemYet;
    }

    public void setGiaNiemYet(int giaNiemYet) {
        this.giaNiemYet = giaNiemYet;
    }

    public int getEffectiveGiaNhap() {
        if (giaNhap > 0) {
            return giaNhap;
        }
        return (int) (Math.round(giathanh * 0.82 / 10000.0) * 10000L);
    }

    public int getEffectiveGiaNiemYet() {
        if (giaNiemYet > 0 && giaNiemYet > giathanh) {
            return giaNiemYet;
        }
        return (int) (Math.round(giathanh * 1.08 / 10000.0) * 10000L);
    }

    public int getPhanTramGiamNiemYet() {
        int listed = getEffectiveGiaNiemYet();
        if (listed <= giathanh || listed <= 0) {
            return 0;
        }
        return Math.max(1, (int) Math.round((listed - giathanh) * 100.0 / listed));
    }

    public String getEffectiveLoaiSanPham() {
        if (this instanceof Laptop || LOAI_LAPTOP.equalsIgnoreCase(loaiSanPham)) {
            return LOAI_LAPTOP;
        }
        return LOAI_DIEN_THOAI;
    }

    public String getLoaiSanPhamLabel() {
        return LOAI_LAPTOP.equals(getEffectiveLoaiSanPham()) ? "Laptop" : "Điện thoại";
    }

    public String getFallbackImageUrl() {
        if (LOAI_LAPTOP.equals(getEffectiveLoaiSanPham())) {
            return "/images/laptop.svg";
        }
        String brand = getLoaiHang();
        if (brand != null) {
            String b = brand.toLowerCase(Locale.ROOT);
            if ("apple".equals(b) || "samsung".equals(b) || "oppo".equals(b) || "nokia".equals(b) || "xiaomi".equals(b)) {
                return "/images/" + b + ".svg";
            }
        }
        return "/images/default-device.svg";
    }

    public String getEffectiveImageUrl() {
        if (imageUrl != null && !imageUrl.isBlank()) {
            return imageUrl;
        }
        return getFallbackImageUrl();
    }

    public String getEffectiveCauHinh() {
        if (cauHinh != null && !cauHinh.isBlank()) {
            return cauHinh;
        }
        String os = heDieuHanh != null ? heDieuHanh : "";
        String col = color != null ? color : "";
        String gen = theHe != null ? theHe : "";
        return String.format("%s • %s • %s", os, col, gen).replaceAll("^( • )|( • )$", "");
    }
}
