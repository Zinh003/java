package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class HoaDon implements Serializable {
    private static final long serialVersionUID = -6635439704537664805L;

    private String mahd;
    private String manv;
    private String makh;
    private String timexuat;
    private int tongtien;
    private DanhSachChiTietHoaDon dsCTHD;
    private String tinhTrang;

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
}
