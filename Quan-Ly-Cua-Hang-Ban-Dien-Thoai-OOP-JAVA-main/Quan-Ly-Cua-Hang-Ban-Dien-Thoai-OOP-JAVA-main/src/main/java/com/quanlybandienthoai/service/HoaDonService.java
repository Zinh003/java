package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.ChiTietHoaDon;
import com.quanlybandienthoai.entity.DanhSachChiTietHoaDon;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.entity.PhieuXuat;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HoaDonService {

    private static final String DB_FILE = "dbHoaDon";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("d/M/yyyy");

    private final DbStorageHelper storage;
    private final DienThoaiService dienThoaiService;
    private final PhieuXuatService phieuXuatService;
    private final List<HoaDon> hoaDonList = new ArrayList<>();
    private int count = 0;

    public HoaDonService(DbStorageHelper storage,
                         DienThoaiService dienThoaiService,
                         PhieuXuatService phieuXuatService) {
        this.storage = storage;
        this.dienThoaiService = dienThoaiService;
        this.phieuXuatService = phieuXuatService;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.DanhSachHoaDonData data = storage.load(DB_FILE, DbData.DanhSachHoaDonData.class);
        hoaDonList.clear();
        if (data != null && data.hoaDonArrayList != null) {
            hoaDonList.addAll(data.hoaDonArrayList);
            this.count = Math.max(data.count, hoaDonList.size());
        } else {
            save();
        }
    }

    public synchronized String nextId() {
        String id;
        do {
            count++;
            id = String.format("HD%03d", count);
        } while (findById(id) != null);
        return id;
    }

    public synchronized void save() {
        DbData.DanhSachHoaDonData data = new DbData.DanhSachHoaDonData();
        data.hoaDonArrayList = new ArrayList<>(hoaDonList);
        data.count = this.count;
        storage.save(data, DB_FILE);
    }

    public synchronized List<HoaDon> findAll() {
        return new ArrayList<>(hoaDonList);
    }

    public synchronized HoaDon findById(String mahd) {
        if (mahd == null) {
            return null;
        }
        return hoaDonList.stream()
                .filter(hd -> mahd.equals(hd.getMahd()))
                .findFirst()
                .orElse(null);
    }

    public synchronized HoaDon createHoaDon(String makh, String manv, List<ChiTietHoaDon> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Hoa don phai co it nhat 1 san pham.");
        }

        // Gộp các dòng trùng mã điện thoại và kiểm tra tồn kho trước khi trừ
        Map<String, Integer> mergedQty = new LinkedHashMap<>();
        for (ChiTietHoaDon item : items) {
            if (item.getSluong() <= 0) {
                throw new IllegalArgumentException("So luong mua phai > 0.");
            }
            mergedQty.merge(item.getMadienthoai(), item.getSluong(), Integer::sum);
        }

        DanhSachChiTietHoaDon dsCTHD = new DanhSachChiTietHoaDon();
        for (Map.Entry<String, Integer> entry : mergedQty.entrySet()) {
            DienThoai dt = dienThoaiService.findById(entry.getKey());
            if (dt == null) {
                throw new IllegalArgumentException("Khong tim thay dien thoai: " + entry.getKey());
            }
            if (dt.getSoLuong() < entry.getValue()) {
                throw new IllegalArgumentException("Dien thoai " + dt.getTenDienThoai()
                        + " chi con " + dt.getSoLuong() + " trong kho.");
            }
        }

        for (Map.Entry<String, Integer> entry : mergedQty.entrySet()) {
            DienThoai dt = dienThoaiService.findById(entry.getKey());
            dt.mua(entry.getValue());
            dsCTHD.addOrUpdate(dt.getMaDienThoai(), entry.getValue(), dt.getGiathanh());
        }
        dienThoaiService.save();

        String timeXuat = LocalDate.now().format(DATE_FMT);
        HoaDon hoaDon = new HoaDon(
                nextId(),
                manv == null ? "" : manv,
                makh,
                timeXuat,
                dsCTHD.tinhTongTien(),
                dsCTHD,
                "Dang cho xac nhan"
        );
        hoaDonList.add(hoaDon);
        save();
        return hoaDon;
    }

    public synchronized void confirmHoaDon(String mahd, String manv) {
        HoaDon hoaDon = findById(mahd);
        if (hoaDon == null) {
            throw new IllegalArgumentException("Khong tim thay hoa don: " + mahd);
        }
        if (!"Dang cho xac nhan".equals(hoaDon.getTinhTrang())) {
            throw new IllegalStateException("Hoa don khong o trang thai cho xac nhan.");
        }
        hoaDon.setManv(manv);
        hoaDon.setTinhTrang("Da xac nhan");
        phieuXuatService.createFromHoaDon(hoaDon);
        save();
    }

    public synchronized void confirmExport(String idPhieu, String idNhanVienThuKho) {
        PhieuXuat phieuXuat = phieuXuatService.markExported(idPhieu, idNhanVienThuKho);
        if (phieuXuat.getIDHoaDon() != null) {
            HoaDon hoaDon = findById(phieuXuat.getIDHoaDon());
            if (hoaDon != null) {
                hoaDon.setTinhTrang("Da xuat kho");
                save();
            }
        }
    }

    public synchronized void markReceived(String mahd) {
        HoaDon hoaDon = findById(mahd);
        if (hoaDon == null) {
            throw new IllegalArgumentException("Khong tim thay hoa don: " + mahd);
        }
        if (!"Da xuat kho".equals(hoaDon.getTinhTrang())) {
            throw new IllegalStateException("Chi co the xac nhan nhan hang khi hoa don da xuat kho.");
        }
        hoaDon.setTinhTrang("Da nhan hang");
        save();
    }

    public synchronized void updateItemQuantity(String mahd, String maDienThoai, int newQty) {
        HoaDon hoaDon = findById(mahd);
        if (hoaDon == null || hoaDon.getDsCTHD() == null) {
            throw new IllegalArgumentException("Khong tim thay hoa don: " + mahd);
        }
        if (newQty <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0.");
        }
        ChiTietHoaDon ct = hoaDon.getDsCTHD().timKiemTheoMaDienThoai(maDienThoai);
        if (ct == null) {
            throw new IllegalArgumentException("Khong co dien thoai nay trong hoa don.");
        }
        ct.setSluong(newQty);
        hoaDon.setTongtien(hoaDon.getDsCTHD().tinhTongTien());
        save();
    }

    public synchronized void removeItem(String mahd, String maDienThoai) {
        HoaDon hoaDon = findById(mahd);
        if (hoaDon == null || hoaDon.getDsCTHD() == null) {
            throw new IllegalArgumentException("Khong tim thay hoa don: " + mahd);
        }
        ChiTietHoaDon ct = hoaDon.getDsCTHD().timKiemTheoMaDienThoai(maDienThoai);
        if (ct != null) {
            hoaDon.getDsCTHD().delete(ct);
            hoaDon.setTongtien(hoaDon.getDsCTHD().tinhTongTien());
            save();
        }
    }

    public synchronized boolean delete(String mahd) {
        boolean removed = hoaDonList.removeIf(hd -> mahd.equals(hd.getMahd()));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<HoaDon> search(String keyword, String tinhTrang) {
        String kw = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT).trim();
        Integer money = null;
        if (!kw.isEmpty()) {
            try {
                money = Integer.parseInt(kw);
            } catch (NumberFormatException ignored) {
            }
        }
        final Integer exactMoney = money;

        return hoaDonList.stream()
                .filter(hd -> {
                    if (tinhTrang != null && !tinhTrang.isBlank() && !tinhTrang.equals(hd.getTinhTrang())) {
                        return false;
                    }
                    if (kw.isEmpty()) {
                        return true;
                    }
                    return contains(hd.getMahd(), kw)
                            || contains(hd.getMakh(), kw)
                            || contains(hd.getManv(), kw)
                            || contains(hd.getTinhTrang(), kw)
                            || contains(hd.getTimexuat(), kw)
                            || (exactMoney != null && hd.getTongtien() == exactMoney);
                })
                .collect(Collectors.toList());
    }

    public synchronized long getTotalRevenueCompleted() {
        return hoaDonList.stream()
                .filter(hd -> "Da nhan hang".equals(hd.getTinhTrang()))
                .mapToLong(HoaDon::getTongtien)
                .sum();
    }

    public synchronized long getTotalRevenueAllActive() {
        return hoaDonList.stream()
                .mapToLong(HoaDon::getTongtien)
                .sum();
    }

    public synchronized long countByStatus(String status) {
        return hoaDonList.stream()
                .filter(hd -> status.equals(hd.getTinhTrang()))
                .count();
    }

    public synchronized Map<String, Long> getRevenueByBrand() {
        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("Apple", 0L);
        stats.put("Samsung", 0L);
        stats.put("Oppo", 0L);
        stats.put("Nokia", 0L);

        for (HoaDon hd : hoaDonList) {
            if (hd.getDsCTHD() == null || hd.getDsCTHD().getCthd() == null) {
                continue;
            }
            for (ChiTietHoaDon ct : hd.getDsCTHD().getCthd()) {
                DienThoai dt = dienThoaiService.findById(ct.getMadienthoai());
                if (dt != null) {
                    long amount = (long) ct.getSluong() * ct.getGia();
                    stats.merge(dt.getLoaiHang(), amount, Long::sum);
                }
            }
        }
        return stats;
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
