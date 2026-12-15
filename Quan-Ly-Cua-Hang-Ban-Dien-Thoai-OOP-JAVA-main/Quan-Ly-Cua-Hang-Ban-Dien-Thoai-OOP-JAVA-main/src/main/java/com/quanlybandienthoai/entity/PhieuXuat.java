package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class PhieuXuat extends Phieu implements Serializable {
    private static final long serialVersionUID = -6162639388682557557L;

    private String IDNhanVienThuKho;
    private String IDHoaDon;
    private String tinhTrang = "Cho xuat kho";

    public PhieuXuat() {
        super();
    }

    public PhieuXuat(String IDPhieu, String date, String IDNhanVienBanHang, String IDNhanVienThuKho,
                     DSChiTietPhieu dsChiTietPhieu, int sumMoney, String IDHoaDon) {
        super(IDPhieu, date, dsChiTietPhieu, sumMoney, IDNhanVienBanHang);
        this.IDNhanVienThuKho = IDNhanVienThuKho;
        this.IDHoaDon = IDHoaDon;
    }

    public String getIDNhanVienThuKho() {
        return IDNhanVienThuKho;
    }

    public void setIDNhanVienThuKho(String IDNhanVienThuKho) {
        this.IDNhanVienThuKho = IDNhanVienThuKho;
    }

    public String getIDHoaDon() {
        return IDHoaDon;
    }

    public void setIDHoaDon(String IDHoaDon) {
        this.IDHoaDon = IDHoaDon;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }
}
