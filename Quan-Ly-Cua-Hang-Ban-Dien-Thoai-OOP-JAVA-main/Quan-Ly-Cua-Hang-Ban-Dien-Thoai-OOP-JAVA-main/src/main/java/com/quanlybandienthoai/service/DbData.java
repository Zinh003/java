package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.BaoHanh;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.entity.KhuyenMai;
import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.entity.NhaCungCap;
import com.quanlybandienthoai.entity.NhaSX;
import com.quanlybandienthoai.entity.PhieuNhap;
import com.quanlybandienthoai.entity.PhieuXuat;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Các lớp container tương thích với cấu trúc serialized của các file db* gốc
 * trong package QuanLyBanDienThoai.
 */
final class DbData {

    private DbData() {
    }

    static class ShopData implements Serializable {
        private static final long serialVersionUID = 7944072733879397671L;
        ArrayList<Nguoi> listNguoi = new ArrayList<>();
    }

    static class DanhSachDTData implements Serializable {
        private static final long serialVersionUID = 7245001044735527133L;
        protected DienThoai[] listDT = new DienThoai[0];
        int count = 0;
    }

    static class DanhSachNSXData implements Serializable {
        private static final long serialVersionUID = -872566765877889916L;
        protected NhaSX[] nsxArray = new NhaSX[0];
        int count = 0;
    }

    static class DanhSachNhaCungCapData implements Serializable {
        private static final long serialVersionUID = -49766054804876121L;
        ArrayList<NhaCungCap> listNhaCungCap = new ArrayList<>();
        int count = 0;
    }

    static class DanhSachHoaDonData implements Serializable {
        private static final long serialVersionUID = 5807631107322235176L;
        ArrayList<HoaDon> hoaDonArrayList = new ArrayList<>();
        int count = 0;
    }

    static class DSPhieuNhapData implements Serializable {
        private static final long serialVersionUID = -8410157158140238813L;
        ArrayList<PhieuNhap> dsPhieuNhap = new ArrayList<>();
        int count = 0;
    }

    static class DSPhieuXuatData implements Serializable {
        private static final long serialVersionUID = -5869079490841048880L;
        ArrayList<PhieuXuat> dsPhieuXuat = new ArrayList<>();
        int count = 0;
    }

    static class DSBaoHanhData implements Serializable {
        private static final long serialVersionUID = 1L;
        ArrayList<BaoHanh> dsBaoHanh = new ArrayList<>();
        int count = 0;
    }

    static class DSKhuyenMaiData implements Serializable {
        private static final long serialVersionUID = 1L;
        ArrayList<KhuyenMai> dsKhuyenMai = new ArrayList<>();
    }
}
