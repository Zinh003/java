package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class KhuyenMai implements Serializable {
    private static final long serialVersionUID = 1L;

    private String maGiamGia;
    private String tenChuongTrinh;
    private int phanTramGiam;
    private String ngayBatDau;
    private String ngayKetThuc;
    private boolean trangThai;
    private int soLuotDaDung;

    public KhuyenMai() {
        this.trangThai = true;
    }

    public KhuyenMai(String maGiamGia, String tenChuongTrinh, int phanTramGiam,
                     String ngayBatDau, String ngayKetThuc, boolean trangThai, int soLuotDaDung) {
        this.maGiamGia = maGiamGia;
        this.tenChuongTrinh = tenChuongTrinh;
        this.phanTramGiam = phanTramGiam;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.trangThai = trangThai;
        this.soLuotDaDung = soLuotDaDung;
    }

    public String getMaGiamGia() {
        return maGiamGia;
    }

    public void setMaGiamGia(String maGiamGia) {
        this.maGiamGia = maGiamGia;
    }

    public String getTenChuongTrinh() {
        return tenChuongTrinh;
    }

    public void setTenChuongTrinh(String tenChuongTrinh) {
        this.tenChuongTrinh = tenChuongTrinh;
    }

    public int getPhanTramGiam() {
        return phanTramGiam;
    }

    public void setPhanTramGiam(int phanTramGiam) {
        this.phanTramGiam = phanTramGiam;
    }

    public String getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(String ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public String getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(String ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    public boolean isTrangThai() {
        return trangThai;
    }

    public void setTrangThai(boolean trangThai) {
        this.trangThai = trangThai;
    }

    public int getSoLuotDaDung() {
        return soLuotDaDung;
    }

    public void setSoLuotDaDung(int soLuotDaDung) {
        this.soLuotDaDung = soLuotDaDung;
    }
}
