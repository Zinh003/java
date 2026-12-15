package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.ChiTietPhieu;
import com.quanlybandienthoai.entity.DSChiTietPhieu;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.PhieuNhap;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class PhieuNhapService {

    private static final String DB_FILE = "dbPhieuNhap";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("d/M/yyyy");

    private final DbStorageHelper storage;
    private final DienThoaiService dienThoaiService;
    private final List<PhieuNhap> dsPhieuNhap = new ArrayList<>();
    private int count = 0;

    public PhieuNhapService(DbStorageHelper storage, DienThoaiService dienThoaiService) {
        this.storage = storage;
        this.dienThoaiService = dienThoaiService;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.DSPhieuNhapData data = storage.load(DB_FILE, DbData.DSPhieuNhapData.class);
        dsPhieuNhap.clear();
        if (data != null && data.dsPhieuNhap != null) {
            dsPhieuNhap.addAll(data.dsPhieuNhap);
            this.count = Math.max(data.count, dsPhieuNhap.size());
            if (normalizeLegacyAmounts()) {
                save();
            }
        } else {
            save();
        }
    }

    private boolean normalizeLegacyAmounts() {
        boolean changed = false;
        for (PhieuNhap pn : dsPhieuNhap) {
            if (pn.getDsChiTietPhieu() != null) {
                for (ChiTietPhieu ct : pn.getDsChiTietPhieu().getChiTietList()) {
                    if (ct.getDonGia() > 0 && ct.getDonGia() < 100_000) {
                        ct.setDonGia(ct.getDonGia() * 820);
                        changed = true;
                    }
                }
                if (pn.getSumMoney() > 0 && pn.getSumMoney() < 100_000) {
                    pn.setSumMoney(pn.getDsChiTietPhieu().tinhTongTien());
                    changed = true;
                }
            }
        }
        return changed;
    }

    public synchronized String nextId() {
        String id;
        do {
            count++;
            id = String.format("PN%03d", count);
        } while (findById(id) != null);
        return id;
    }

    public synchronized void save() {
        DbData.DSPhieuNhapData data = new DbData.DSPhieuNhapData();
        data.dsPhieuNhap = new ArrayList<>(dsPhieuNhap);
        data.count = this.count;
        storage.save(data, DB_FILE);
    }

    public synchronized List<PhieuNhap> findAll() {
        return new ArrayList<>(dsPhieuNhap);
    }

    public synchronized PhieuNhap findById(String idPhieu) {
        if (idPhieu == null) {
            return null;
        }
        return dsPhieuNhap.stream()
                .filter(p -> idPhieu.equals(p.getIDPhieu()))
                .findFirst()
                .orElse(null);
    }

    public synchronized PhieuNhap createPhieuNhap(String idNhaCungCap, String idNhanVien, List<ChiTietPhieu> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Phieu nhap phai co it nhat 1 dien thoai.");
        }
        DSChiTietPhieu dsChiTiet = new DSChiTietPhieu();
        for (ChiTietPhieu item : items) {
            if (item.getSoLuong() <= 0) {
                throw new IllegalArgumentException("So luong nhap phai > 0.");
            }
            DienThoai dt = dienThoaiService.findById(item.getIDDienThoai());
            if (dt == null) {
                throw new IllegalArgumentException("Khong tim thay dien thoai: " + item.getIDDienThoai());
            }
            int donGia = item.getDonGia() > 0 ? item.getDonGia() : dt.getEffectiveGiaNhap();
            ChiTietPhieu existing = dsChiTiet.search(item.getIDDienThoai());
            if (existing != null) {
                existing.setSoLuong(existing.getSoLuong() + item.getSoLuong());
            } else {
                dsChiTiet.add(new ChiTietPhieu(item.getIDDienThoai(), item.getSoLuong(), donGia));
            }
        }

        for (ChiTietPhieu ct : dsChiTiet.getChiTietList()) {
            DienThoai dt = dienThoaiService.findById(ct.getIDDienThoai());
            dt.setSoLuong(dt.getSoLuong() + ct.getSoLuong());
        }
        dienThoaiService.save();

        String dateNow = LocalDate.now().format(DATE_FMT);
        PhieuNhap phieuNhap = new PhieuNhap(nextId(), dateNow, idNhaCungCap, idNhanVien, dsChiTiet, dsChiTiet.tinhTongTien());
        dsPhieuNhap.add(phieuNhap);
        save();
        return phieuNhap;
    }

    public synchronized boolean delete(String idPhieu) {
        boolean removed = dsPhieuNhap.removeIf(p -> idPhieu.equals(p.getIDPhieu()));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<PhieuNhap> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }
        String kw = keyword.toLowerCase(Locale.ROOT).trim();
        Integer money = null;
        try {
            money = Integer.parseInt(kw);
        } catch (NumberFormatException ignored) {
        }
        final Integer exactMoney = money;

        return dsPhieuNhap.stream()
                .filter(p -> contains(p.getIDPhieu(), kw)
                        || contains(p.getIDNhaCungCap(), kw)
                        || contains(p.getDate(), kw)
                        || contains(p.getIDNhanVien(), kw)
                        || (exactMoney != null && p.getSumMoney() == exactMoney))
                .collect(Collectors.toList());
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
