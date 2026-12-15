package com.quanlybandienthoai.entity;

import java.io.Serializable;
import java.util.ArrayList;

public class DanhSachChiTietHoaDon implements Serializable {
    private static final long serialVersionUID = -6079535843378509260L;

    private ArrayList<ChiTietHoaDon> cthd = new ArrayList<>();

    public DanhSachChiTietHoaDon() {
    }

    public ChiTietHoaDon timKiemTheoMaDienThoai(String maDienThoai) {
        return cthd.stream()
                .filter(x -> x.getMadienthoai().equals(maDienThoai))
                .findFirst()
                .orElse(null);
    }

    public void addOrUpdate(String maDienThoai, int soLuong, int gia) {
        ChiTietHoaDon existing = timKiemTheoMaDienThoai(maDienThoai);
        if (existing != null) {
            existing.setSluong(existing.getSluong() + soLuong);
        } else {
            cthd.add(new ChiTietHoaDon(maDienThoai, soLuong, gia));
        }
    }

    public void delete(ChiTietHoaDon chiTietHoaDon) {
        cthd.remove(chiTietHoaDon);
    }

    public int tinhTongTien() {
        int sumMoney = 0;
        for (ChiTietHoaDon item : cthd) {
            sumMoney += item.getGia() * item.getSluong();
        }
        return sumMoney;
    }

    public ArrayList<ChiTietHoaDon> getCthd() {
        return cthd;
    }

    public void setCthd(ArrayList<ChiTietHoaDon> cthd) {
        this.cthd = cthd;
    }
}
