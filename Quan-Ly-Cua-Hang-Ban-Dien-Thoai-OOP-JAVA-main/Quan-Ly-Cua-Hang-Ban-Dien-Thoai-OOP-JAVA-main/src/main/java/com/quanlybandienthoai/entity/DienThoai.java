package com.quanlybandienthoai.entity;

import java.io.Serializable;

public abstract class DienThoai implements Serializable {
    private static final long serialVersionUID = -5784044727549410369L;

    protected String maDienThoai;
    protected String tenDienThoai;
    protected String maNSX;
    protected String color;
    protected int giathanh;
    protected String theHe;
    protected String maNhaCungCap;
    protected String heDieuHanh;
    protected int soLuong;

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
}
