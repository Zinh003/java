package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class BaoHanh implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String TRANG_THAI_DANG_SUA = "Đang sửa";
    public static final String TRANG_THAI_DA_XONG = "Đã xong";
    public static final String TRANG_THAI_DA_TRA = "Đã trả khách";

    private String maPhieuBH;
    private String maHoaDon;
    private String maKhachHang;
    private String tenKhachHang;
    private String sdtKhachHang;
    private String maDienThoai;
    private String tenDienThoai;
    private String lyDoLoi;
    private String ghiChuKyThuat;
    private String ngayTiepNhan;
    private String ngayTraKhach;
    private String trangThai;

    public BaoHanh() {
        this.trangThai = TRANG_THAI_DANG_SUA;
    }

    public BaoHanh(String maPhieuBH, String maHoaDon, String maKhachHang, String tenKhachHang,
                   String sdtKhachHang, String maDienThoai, String tenDienThoai, String lyDoLoi,
                   String ghiChuKyThuat, String ngayTiepNhan, String ngayTraKhach, String trangThai) {
        this.maPhieuBH = maPhieuBH;
        this.maHoaDon = maHoaDon;
        this.maKhachHang = maKhachHang;
        this.tenKhachHang = tenKhachHang;
        this.sdtKhachHang = sdtKhachHang;
        this.maDienThoai = maDienThoai;
        this.tenDienThoai = tenDienThoai;
        this.lyDoLoi = lyDoLoi;
        this.ghiChuKyThuat = ghiChuKyThuat;
        this.ngayTiepNhan = ngayTiepNhan;
        this.ngayTraKhach = ngayTraKhach;
        this.trangThai = trangThai;
    }

    public String getMaPhieuBH() {
        return maPhieuBH;
    }

    public void setMaPhieuBH(String maPhieuBH) {
        this.maPhieuBH = maPhieuBH;
    }

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public String getMaKhachHang() {
        return maKhachHang;
    }

    public void setMaKhachHang(String maKhachHang) {
        this.maKhachHang = maKhachHang;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }

    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    public String getSdtKhachHang() {
        return sdtKhachHang;
    }

    public void setSdtKhachHang(String sdtKhachHang) {
        this.sdtKhachHang = sdtKhachHang;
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

    public String getLyDoLoi() {
        return lyDoLoi;
    }

    public void setLyDoLoi(String lyDoLoi) {
        this.lyDoLoi = lyDoLoi;
    }

    public String getGhiChuKyThuat() {
        return ghiChuKyThuat;
    }

    public void setGhiChuKyThuat(String ghiChuKyThuat) {
        this.ghiChuKyThuat = ghiChuKyThuat;
    }

    public String getNgayTiepNhan() {
        return ngayTiepNhan;
    }

    public void setNgayTiepNhan(String ngayTiepNhan) {
        this.ngayTiepNhan = ngayTiepNhan;
    }

    public String getNgayTraKhach() {
        return ngayTraKhach;
    }

    public void setNgayTraKhach(String ngayTraKhach) {
        this.ngayTraKhach = ngayTraKhach;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}
