package com.quanlybandienthoai.entity;

import java.io.Serializable;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class HoaDon implements Serializable {
    private static final long serialVersionUID = -6635439704537664805L;

    public static final String PTTT_TIEN_MAT = "Tiền mặt";
    public static final String PTTT_CHUYEN_KHOAN_QR = "Chuyển khoản QR";
    public static final String PTTT_TRA_GOP = "Trả góp";

    private String mahd;
    private String manv;
    private String makh;
    private String timexuat;
    private int tongtien;
    private DanhSachChiTietHoaDon dsCTHD;
    private String tinhTrang;
    private String maGiamGia;
    private int phanTramGiam;
    private int soTienGiam;
    private String hinhThucThanhToan;
    private int phanTramTraTruoc;
    private int soTienTraTruoc;
    private int kyHanTraGop;
    private int tienGopHangThang;
    private String maThuCu;
    private int soTienThuCu;

    public HoaDon() {
        this.mahd = null;
        this.tongtien = 0;
        this.dsCTHD = new DanhSachChiTietHoaDon();
    }

    public HoaDon(String mahd, String manv, String makh, String timexuat,
                  int tongtien, DanhSachChiTietHoaDon dsCTHD, String tinhTrang) {
        this.mahd = mahd;
        this.manv = manv;
        this.makh = makh;
        this.timexuat = timexuat;
        this.tongtien = tongtien;
        this.dsCTHD = dsCTHD;
        this.tinhTrang = tinhTrang;
    }

    public String getMahd() {
        return mahd;
    }

    public void setMahd(String mahd) {
        this.mahd = mahd;
    }

    public String getManv() {
        return manv;
    }

    public void setManv(String manv) {
        this.manv = manv;
    }

    public String getMakh() {
        return makh;
    }

    public void setMakh(String makh) {
        this.makh = makh;
    }

    public String getTimexuat() {
        return timexuat;
    }

    public void setTimexuat(String timexuat) {
        this.timexuat = timexuat;
    }

    public int getTongtien() {
        return tongtien;
    }

    public void setTongtien(int tongtien) {
        this.tongtien = tongtien;
    }

    public DanhSachChiTietHoaDon getDsCTHD() {
        return dsCTHD;
    }

    public void setDsCTHD(DanhSachChiTietHoaDon dsCTHD) {
        this.dsCTHD = dsCTHD;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    public String getMaGiamGia() {
        return maGiamGia;
    }

    public void setMaGiamGia(String maGiamGia) {
        this.maGiamGia = maGiamGia;
    }

    public int getPhanTramGiam() {
        return phanTramGiam;
    }

    public void setPhanTramGiam(int phanTramGiam) {
        this.phanTramGiam = phanTramGiam;
    }

    public int getSoTienGiam() {
        return soTienGiam;
    }

    public void setSoTienGiam(int soTienGiam) {
        this.soTienGiam = soTienGiam;
    }

    public String getHinhThucThanhToan() {
        return hinhThucThanhToan;
    }

    public void setHinhThucThanhToan(String hinhThucThanhToan) {
        this.hinhThucThanhToan = hinhThucThanhToan;
    }

    public String getEffectivePaymentMethod() {
        return (hinhThucThanhToan == null || hinhThucThanhToan.isBlank()) ? PTTT_TIEN_MAT : hinhThucThanhToan;
    }

    public int getPhanTramTraTruoc() {
        return phanTramTraTruoc;
    }

    public void setPhanTramTraTruoc(int phanTramTraTruoc) {
        this.phanTramTraTruoc = phanTramTraTruoc;
    }

    public int getSoTienTraTruoc() {
        return soTienTraTruoc;
    }

    public void setSoTienTraTruoc(int soTienTraTruoc) {
        this.soTienTraTruoc = soTienTraTruoc;
    }

    public int getKyHanTraGop() {
        return kyHanTraGop;
    }

    public void setKyHanTraGop(int kyHanTraGop) {
        this.kyHanTraGop = kyHanTraGop;
    }

    public int getTienGopHangThang() {
        return tienGopHangThang;
    }

    public void setTienGopHangThang(int tienGopHangThang) {
        this.tienGopHangThang = tienGopHangThang;
    }

    public String getMaThuCu() {
        return maThuCu;
    }

    public void setMaThuCu(String maThuCu) {
        this.maThuCu = maThuCu;
    }

    public int getSoTienThuCu() {
        return soTienThuCu;
    }

    public void setSoTienThuCu(int soTienThuCu) {
        this.soTienThuCu = soTienThuCu;
    }

    public String getVietQrUrl() {
        String info = URLEncoder.encode("Thanh toan " + (mahd != null ? mahd : ""), StandardCharsets.UTF_8)
                .replace("+", "%20");
        return "https://img.vietqr.io/image/MB-0399998888-compact2.png?amount="
                + Math.max(0, tongtien)
                + "&addInfo=" + info
                + "&accountName=PHONESHOP";
    }
}
