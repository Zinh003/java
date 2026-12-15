package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class ChiTietHoaDon implements Serializable {
    private static final long serialVersionUID = -2909280752025676758L;

    public String madienthoai;
    public int sluong;
    public int gia;

    public ChiTietHoaDon() {
        this.madienthoai = null;
        this.sluong = 0;
        this.gia = 0;
    }

    public ChiTietHoaDon(String madienthoai, int sluong, int gia) {
        this.madienthoai = madienthoai;
        this.sluong = sluong;
        this.gia = gia;
    }

    public String getMadienthoai() {
        return madienthoai;
    }

    public void setMadienthoai(String madienthoai) {
        this.madienthoai = madienthoai;
    }

    public int getSluong() {
        return sluong;
    }

    public void setSluong(int sluong) {
        this.sluong = sluong;
    }

    public int getGia() {
        return gia;
    }

    public void setGia(int gia) {
        this.gia = gia;
    }
}
