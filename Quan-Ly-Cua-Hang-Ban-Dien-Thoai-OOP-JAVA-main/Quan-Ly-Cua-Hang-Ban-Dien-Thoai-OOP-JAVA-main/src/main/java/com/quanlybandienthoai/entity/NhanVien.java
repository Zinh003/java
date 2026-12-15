package com.quanlybandienthoai.entity;

import java.io.Serializable;

public abstract class NhanVien extends Nguoi implements Serializable {
    private static final long serialVersionUID = -7383856523811923592L;

    protected int mucLuong;

    public NhanVien() {
        super();
    }

    public NhanVien(String id, String hoTen, String diaChi, String SDT, String ngaySinh,
                    String gioiTinh, String CMND, String password, int mucLuong) {
        super(id, hoTen, diaChi, SDT, ngaySinh, gioiTinh, CMND, password);
        this.mucLuong = mucLuong;
    }

    @Override
    public String toString() {
        return super.toString() + "-" + mucLuong;
    }

    public int getMucLuong() {
        return mucLuong;
    }

    public void setMucLuong(int mucLuong) {
        this.mucLuong = mucLuong;
    }
}
