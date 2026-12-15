package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class ChiTietPhieu implements Serializable {
    private static final long serialVersionUID = 4721523532060140064L;

    private String IDDienThoai;
    private int soLuong;
    private int donGia;

    public ChiTietPhieu() {
    }

    public ChiTietPhieu(String IDDienThoai, int soLuong, int donGia) {
        this.IDDienThoai = IDDienThoai;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    @Override
    public String toString() {
        return IDDienThoai + "-" + soLuong + "-" + donGia;
    }

    public String getIDDienThoai() {
        return IDDienThoai;
    }

    public void setIDDienThoai(String IDDienThoai) {
        this.IDDienThoai = IDDienThoai;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public int getDonGia() {
        return donGia;
    }

    public void setDonGia(int donGia) {
        this.donGia = donGia;
    }
}
