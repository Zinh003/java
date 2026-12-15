package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.ChiTietHoaDon;
import com.quanlybandienthoai.entity.ChiTietPhieu;
import com.quanlybandienthoai.entity.DSChiTietPhieu;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.entity.PhieuXuat;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class PhieuXuatService {

    private static final String DB_FILE = "dbPhieuXuat";

    private final DbStorageHelper storage;
    private final List<PhieuXuat> dsPhieuXuat = new ArrayList<>();
    private int count = 0;

    public PhieuXuatService(DbStorageHelper storage) {
        this.storage = storage;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.DSPhieuXuatData data = storage.load(DB_FILE, DbData.DSPhieuXuatData.class);
        dsPhieuXuat.clear();
        if (data != null && data.dsPhieuXuat != null) {
            dsPhieuXuat.addAll(data.dsPhieuXuat);
            this.count = Math.max(data.count, dsPhieuXuat.size());
            boolean changed = false;
            for (PhieuXuat px : dsPhieuXuat) {
                if (px.getDsChiTietPhieu() != null) {
                    for (ChiTietPhieu ct : px.getDsChiTietPhieu().getChiTietList()) {
                        if (ct.getDonGia() > 0 && ct.getDonGia() < 100_000) {
                            ct.setDonGia(ct.getDonGia() * 1000);
                            changed = true;
                        }
                    }
                    if (px.getSumMoney() > 0 && px.getSumMoney() < 100_000) {
                        px.setSumMoney(px.getDsChiTietPhieu().tinhTongTien());
                        changed = true;
                    }
                }
            }
            if (changed) {
                save();
            }
        } else {
            save();
        }
    }

    public synchronized String nextId() {
        String id;
        do {
            count++;
            id = String.format("PX%03d", count);
        } while (findById(id) != null);
        return id;
    }

    public synchronized void save() {
        DbData.DSPhieuXuatData data = new DbData.DSPhieuXuatData();
        data.dsPhieuXuat = new ArrayList<>(dsPhieuXuat);
        data.count = this.count;
        storage.save(data, DB_FILE);
    }

    public synchronized List<PhieuXuat> findAll() {
        return new ArrayList<>(dsPhieuXuat);
    }

    public synchronized PhieuXuat findById(String idPhieu) {
        if (idPhieu == null) {
            return null;
        }
        return dsPhieuXuat.stream()
                .filter(p -> idPhieu.equals(p.getIDPhieu()))
                .findFirst()
                .orElse(null);
    }

    public synchronized PhieuXuat createFromHoaDon(HoaDon hoaDon) {
        DSChiTietPhieu dsctp = new DSChiTietPhieu();
        if (hoaDon.getDsCTHD() != null && hoaDon.getDsCTHD().getCthd() != null) {
            for (ChiTietHoaDon cthd : hoaDon.getDsCTHD().getCthd()) {
                dsctp.add(new ChiTietPhieu(cthd.getMadienthoai(), cthd.getSluong(), cthd.getGia()));
            }
        }
        PhieuXuat phieuXuat = new PhieuXuat(
                nextId(),
                hoaDon.getTimexuat(),
                hoaDon.getManv(),
                "",
                dsctp,
                dsctp.tinhTongTien(),
                hoaDon.getMahd()
        );
        dsPhieuXuat.add(phieuXuat);
        save();
        return phieuXuat;
    }

    public synchronized PhieuXuat markExported(String idPhieu, String idNhanVienThuKho) {
        PhieuXuat phieuXuat = findById(idPhieu);
        if (phieuXuat == null) {
            throw new IllegalArgumentException("Khong tim thay phieu xuat: " + idPhieu);
        }
        if ("Da xuat kho".equals(phieuXuat.getTinhTrang())) {
            return phieuXuat;
        }
        phieuXuat.setIDNhanVienThuKho(idNhanVienThuKho);
        phieuXuat.setTinhTrang("Da xuat kho");
        save();
        return phieuXuat;
    }

    public synchronized boolean delete(String idPhieu) {
        boolean removed = dsPhieuXuat.removeIf(p -> idPhieu.equals(p.getIDPhieu()));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<PhieuXuat> search(String keyword) {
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

        return dsPhieuXuat.stream()
                .filter(p -> contains(p.getIDPhieu(), kw)
                        || contains(p.getIDHoaDon(), kw)
                        || contains(p.getDate(), kw)
                        || contains(p.getIDNhanVien(), kw)
                        || contains(p.getIDNhanVienThuKho(), kw)
                        || contains(p.getTinhTrang(), kw)
                        || (exactMoney != null && p.getSumMoney() == exactMoney))
                .collect(Collectors.toList());
    }

    public synchronized long countPending() {
        return dsPhieuXuat.stream()
                .filter(p -> "Cho xuat kho".equals(p.getTinhTrang()))
                .count();
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
