package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class PhieuNhap extends Phieu implements Serializable {
    private static final long serialVersionUID = 8313677922992445094L;

    private String IDNhaCungCap;

    public PhieuNhap() {
        super();
    }

    public PhieuNhap(String IDPhieu, String date, String IDNhaCungCap, String IDNhanVien,
                     DSChiTietPhieu dsChiTietPhieu, int sumMoney) {
        super(IDPhieu, date, dsChiTietPhieu, sumMoney, IDNhanVien);
        this.IDNhaCungCap = IDNhaCungCap;
    }

    @Override
    public String toString() {
        return super.toString() + "-" + IDNhaCungCap;
    }

    public String getIDNhaCungCap() {
        return IDNhaCungCap;
    }

    public void setIDNhaCungCap(String IDNhaCungCap) {
        this.IDNhaCungCap = IDNhaCungCap;
    }
}
