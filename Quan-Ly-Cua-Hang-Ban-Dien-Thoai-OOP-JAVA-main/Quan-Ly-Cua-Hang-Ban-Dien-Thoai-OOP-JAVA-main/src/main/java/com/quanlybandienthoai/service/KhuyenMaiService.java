package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.KhuyenMai;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class KhuyenMaiService {

    private static final String DB_FILE = "dbKhuyenMai";

    private final DbStorageHelper storage;
    private final List<KhuyenMai> listKhuyenMai = new ArrayList<>();

    public KhuyenMaiService(DbStorageHelper storage) {
        this.storage = storage;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.DSKhuyenMaiData data = storage.load(DB_FILE, DbData.DSKhuyenMaiData.class);
        listKhuyenMai.clear();
        if (data != null && data.dsKhuyenMai != null) {
            listKhuyenMai.addAll(data.dsKhuyenMai);
        } else {
            seedDefaultData();
            save();
        }
    }

    private void seedDefaultData() {
        listKhuyenMai.add(new KhuyenMai("GIAM10", "Ưu đãi khách hàng mới 10%", 10, "01/01/2026", "31/12/2026", true, 0));
        listKhuyenMai.add(new KhuyenMai("VIP20", "Khuyến mãi thành viên VIP 20%", 20, "01/01/2026", "31/12/2026", true, 0));
        listKhuyenMai.add(new KhuyenMai("SUMMER5", "Giảm nhiệt mùa hè 5%", 5, "01/06/2026", "30/09/2026", true, 0));
    }

    public synchronized void save() {
        DbData.DSKhuyenMaiData data = new DbData.DSKhuyenMaiData();
        data.dsKhuyenMai = new ArrayList<>(listKhuyenMai);
        storage.save(data, DB_FILE);
    }

    public synchronized List<KhuyenMai> findAll() {
        return new ArrayList<>(listKhuyenMai);
    }

    public synchronized List<KhuyenMai> findActive() {
        return listKhuyenMai.stream()
                .filter(KhuyenMai::isTrangThai)
                .collect(Collectors.toList());
    }

    public synchronized KhuyenMai findByCode(String code) {
        if (code == null || code.isBlank()) {
            return null;
        }
        String normalized = code.trim().toUpperCase(Locale.ROOT);
        return listKhuyenMai.stream()
                .filter(km -> normalized.equalsIgnoreCase(km.getMaGiamGia()))
                .findFirst()
                .orElse(null);
    }

    public synchronized KhuyenMai create(String maGiamGia, String tenChuongTrinh, int phanTramGiam,
                                         String ngayBatDau, String ngayKetThuc, boolean trangThai) {
        if (maGiamGia == null || maGiamGia.isBlank()) {
            throw new IllegalArgumentException("Mã giảm giá không được để trống.");
        }
        String code = maGiamGia.trim().toUpperCase(Locale.ROOT);
        if (findByCode(code) != null) {
            throw new IllegalArgumentException("Mã giảm giá đã tồn tại: " + code);
        }
        if (phanTramGiam < 1 || phanTramGiam > 100) {
            throw new IllegalArgumentException("Phần trăm giảm giá phải từ 1% đến 100%.");
        }
        KhuyenMai km = new KhuyenMai(code, tenChuongTrinh, phanTramGiam, ngayBatDau, ngayKetThuc, trangThai, 0);
        listKhuyenMai.add(km);
        save();
        return km;
    }

    public synchronized void update(String maGiamGia, String tenChuongTrinh, int phanTramGiam,
                                    String ngayBatDau, String ngayKetThuc, boolean trangThai) {
        KhuyenMai km = findByCode(maGiamGia);
        if (km == null) {
            throw new IllegalArgumentException("Không tìm thấy mã giảm giá: " + maGiamGia);
        }
        if (phanTramGiam < 1 || phanTramGiam > 100) {
            throw new IllegalArgumentException("Phần trăm giảm giá phải từ 1% đến 100%.");
        }
        km.setTenChuongTrinh(tenChuongTrinh);
        km.setPhanTramGiam(phanTramGiam);
        km.setNgayBatDau(ngayBatDau);
        km.setNgayKetThuc(ngayKetThuc);
        km.setTrangThai(trangThai);
        save();
    }

    public synchronized void toggleStatus(String maGiamGia) {
        KhuyenMai km = findByCode(maGiamGia);
        if (km != null) {
            km.setTrangThai(!km.isTrangThai());
            save();
        }
    }

    public synchronized void incrementUsage(String maGiamGia) {
        KhuyenMai km = findByCode(maGiamGia);
        if (km != null) {
            km.setSoLuotDaDung(km.getSoLuotDaDung() + 1);
            save();
        }
    }

    public synchronized boolean delete(String maGiamGia) {
        boolean removed = listKhuyenMai.removeIf(km -> km.getMaGiamGia().equalsIgnoreCase(maGiamGia));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<KhuyenMai> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }
        String kw = keyword.toLowerCase(Locale.ROOT).trim();
        return listKhuyenMai.stream()
                .filter(km -> (km.getMaGiamGia() != null && km.getMaGiamGia().toLowerCase(Locale.ROOT).contains(kw))
                        || (km.getTenChuongTrinh() != null && km.getTenChuongTrinh().toLowerCase(Locale.ROOT).contains(kw)))
                .collect(Collectors.toList());
    }
}
