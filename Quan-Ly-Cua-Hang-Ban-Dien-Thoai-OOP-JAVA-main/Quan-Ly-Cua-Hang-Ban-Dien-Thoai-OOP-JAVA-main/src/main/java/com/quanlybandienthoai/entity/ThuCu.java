package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class ThuCu implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String TRANG_THAI_CHO_AP_DUNG = "Chờ áp dụng";
    public static final String TRANG_THAI_KHO_MAY_CU = "Trong kho máy cũ";

    private String maThuCu;
    private String tenMay;
    private String ngoaiHinh;
    private int phanTramPin;
    private int giaThuMua;
    private String trangThai;
    private String maHoaDonApDung;
    private String ngayThuMua;
    private String ghiChu;

    public ThuCu() {
        this.trangThai = TRANG_THAI_CHO_AP_DUNG;
    }

    public ThuCu(String maThuCu, String tenMay, String ngoaiHinh, int phanTramPin, int giaThuMua,
                 String trangThai, String maHoaDonApDung, String ngayThuMua, String ghiChu) {
        this.maThuCu = maThuCu;
        this.tenMay = tenMay;
        this.ngoaiHinh = ngoaiHinh;
        this.phanTramPin = phanTramPin;
        this.giaThuMua = giaThuMua;
        this.trangThai = trangThai;
        this.maHoaDonApDung = maHoaDonApDung;
        this.ngayThuMua = ngayThuMua;
        this.ghiChu = ghiChu;
    }

    public String getMaThuCu() {
        return maThuCu;
    }

    public void setMaThuCu(String maThuCu) {
        this.maThuCu = maThuCu;
    }

    public String getTenMay() {
        return tenMay;
    }

    public void setTenMay(String tenMay) {
        this.tenMay = tenMay;
    }

    public String getNgoaiHinh() {
        return ngoaiHinh;
    }

    public void setNgoaiHinh(String ngoaiHinh) {
        this.ngoaiHinh = ngoaiHinh;
    }

    public int getPhanTramPin() {
        return phanTramPin;
    }

    public void setPhanTramPin(int phanTramPin) {
        this.phanTramPin = phanTramPin;
    }

    public int getGiaThuMua() {
        return giaThuMua;
    }

    public void setGiaThuMua(int giaThuMua) {
        this.giaThuMua = giaThuMua;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getMaHoaDonApDung() {
        return maHoaDonApDung;
    }

    public void setMaHoaDonApDung(String maHoaDonApDung) {
        this.maHoaDonApDung = maHoaDonApDung;
    }

    public String getNgayThuMua() {
        return ngayThuMua;
    }

    public void setNgayThuMua(String ngayThuMua) {
        this.ngayThuMua = ngayThuMua;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
}
