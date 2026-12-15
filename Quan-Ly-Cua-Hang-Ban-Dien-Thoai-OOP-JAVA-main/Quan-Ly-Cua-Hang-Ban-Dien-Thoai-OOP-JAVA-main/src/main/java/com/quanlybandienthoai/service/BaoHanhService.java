package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.BaoHanh;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.HoaDon;
import com.quanlybandienthoai.entity.Nguoi;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BaoHanhService {

    private static final String DB_FILE = "dbBaoHanh";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("d/M/yyyy");
    private static final Set<String> VALID_STATUSES = Set.of(
            BaoHanh.TRANG_THAI_DANG_SUA,
            BaoHanh.TRANG_THAI_DA_XONG,
            BaoHanh.TRANG_THAI_DA_TRA
    );

    private final DbStorageHelper storage;
    private final HoaDonService hoaDonService;
    private final NguoiService nguoiService;
    private final DienThoaiService dienThoaiService;

    private final List<BaoHanh> listBaoHanh = new ArrayList<>();
    private int count = 0;

    public BaoHanhService(DbStorageHelper storage,
                          HoaDonService hoaDonService,
                          NguoiService nguoiService,
                          DienThoaiService dienThoaiService) {
        this.storage = storage;
        this.hoaDonService = hoaDonService;
        this.nguoiService = nguoiService;
        this.dienThoaiService = dienThoaiService;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.DSBaoHanhData data = storage.load(DB_FILE, DbData.DSBaoHanhData.class);
        listBaoHanh.clear();
        if (data != null && data.dsBaoHanh != null) {
            listBaoHanh.addAll(data.dsBaoHanh);
            this.count = Math.max(data.count, listBaoHanh.size());
        } else {
            seedDefaultData();
            save();
        }
    }

    private void seedDefaultData() {
        HoaDon hd1 = hoaDonService.findById("HD001");
        if (hd1 != null) {
            Nguoi kh = nguoiService.findById(hd1.getMakh());
            String tenKh = kh != null ? kh.getHoTen() : hd1.getMakh();
            String sdt = kh != null ? kh.getSDT() : "";
            listBaoHanh.add(new BaoHanh(
                    nextId(), hd1.getMahd(), hd1.getMakh(), tenKh, sdt,
                    "DT001", "Iphone X", "Pin chai nhanh, sập nguồn khi dưới 20%",
                    "Đã thay pin chính hãng", "10/12/2026", "12/12/2026", BaoHanh.TRANG_THAI_DA_TRA
            ));
        }
        HoaDon hd3 = hoaDonService.findById("HD003");
        if (hd3 != null) {
            Nguoi kh = nguoiService.findById(hd3.getMakh());
            String tenKh = kh != null ? kh.getHoTen() : hd3.getMakh();
            String sdt = kh != null ? kh.getSDT() : "";
            listBaoHanh.add(new BaoHanh(
                    nextId(), hd3.getMahd(), hd3.getMakh(), tenKh, sdt,
                    "DT003", "Oppo A95", "Loa ngoài rè khi bật âm lượng lớn",
                    "Đang kiểm tra phần cứng loa", LocalDate.now().format(DATE_FMT), "", BaoHanh.TRANG_THAI_DANG_SUA
            ));
        }
    }

    public synchronized String nextId() {
        String id;
        do {
            count++;
            id = String.format("BH%03d", count);
        } while (findById(id) != null);
        return id;
    }

    public synchronized void save() {
        DbData.DSBaoHanhData data = new DbData.DSBaoHanhData();
        data.dsBaoHanh = new ArrayList<>(listBaoHanh);
        data.count = this.count;
        storage.save(data, DB_FILE);
    }

    public synchronized List<BaoHanh> findAll() {
        return new ArrayList<>(listBaoHanh);
    }

    public synchronized BaoHanh findById(String maPhieuBH) {
        if (maPhieuBH == null) {
            return null;
        }
        return listBaoHanh.stream()
                .filter(bh -> maPhieuBH.equals(bh.getMaPhieuBH()))
                .findFirst()
                .orElse(null);
    }

    public synchronized BaoHanh tiepNhan(String maHoaDon, String sdtKhachHang,
                                         String maDienThoai, String lyDoLoi, String ghiChuKyThuat) {
        if (maHoaDon == null || maHoaDon.isBlank()) {
            throw new IllegalArgumentException("Vui lòng nhập hoặc chọn mã hóa đơn.");
        }
        HoaDon hd = hoaDonService.findById(maHoaDon.trim());
        if (hd == null) {
            throw new IllegalArgumentException("Không tìm thấy hóa đơn: " + maHoaDon);
        }
        Nguoi kh = nguoiService.findById(hd.getMakh());
        String maKh = hd.getMakh();
        String tenKh = kh != null ? kh.getHoTen() : maKh;
        String sdt = (sdtKhachHang != null && !sdtKhachHang.isBlank())
                ? sdtKhachHang.trim()
                : (kh != null ? kh.getSDT() : "");

        DienThoai dt = dienThoaiService.findById(maDienThoai);
        if (dt == null) {
            throw new IllegalArgumentException("Không tìm thấy điện thoại: " + maDienThoai);
        }
        if (lyDoLoi == null || lyDoLoi.isBlank()) {
            throw new IllegalArgumentException("Vui lòng nhập mô tả lỗi bảo hành.");
        }

        BaoHanh bh = new BaoHanh(
                nextId(),
                hd.getMahd(),
                maKh,
                tenKh,
                sdt,
                dt.getMaDienThoai(),
                dt.getTenDienThoai(),
                lyDoLoi.trim(),
                ghiChuKyThuat == null ? "" : ghiChuKyThuat.trim(),
                LocalDate.now().format(DATE_FMT),
                "",
                BaoHanh.TRANG_THAI_DANG_SUA
        );
        listBaoHanh.add(bh);
        save();
        return bh;
    }

    public synchronized void updateTrangThai(String maPhieuBH, String trangThai, String ghiChuKyThuat) {
        BaoHanh bh = findById(maPhieuBH);
        if (bh == null) {
            throw new IllegalArgumentException("Không tìm thấy phiếu bảo hành: " + maPhieuBH);
        }
        if (!VALID_STATUSES.contains(trangThai)) {
            throw new IllegalArgumentException("Trạng thái bảo hành không hợp lệ: " + trangThai);
        }
        bh.setTrangThai(trangThai);
        if (ghiChuKyThuat != null) {
            bh.setGhiChuKyThuat(ghiChuKyThuat.trim());
        }
        if (BaoHanh.TRANG_THAI_DA_TRA.equals(trangThai)) {
            bh.setNgayTraKhach(LocalDate.now().format(DATE_FMT));
        } else {
            bh.setNgayTraKhach("");
        }
        save();
    }

    public synchronized boolean delete(String maPhieuBH) {
        boolean removed = listBaoHanh.removeIf(bh -> maPhieuBH.equals(bh.getMaPhieuBH()));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<BaoHanh> search(String keyword, String trangThai) {
        String kw = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT).trim();
        return listBaoHanh.stream()
                .filter(bh -> {
                    if (trangThai != null && !trangThai.isBlank() && !trangThai.equals(bh.getTrangThai())) {
                        return false;
                    }
                    if (kw.isEmpty()) {
                        return true;
                    }
                    return contains(bh.getMaPhieuBH(), kw)
                            || contains(bh.getMaHoaDon(), kw)
                            || contains(bh.getSdtKhachHang(), kw)
                            || contains(bh.getMaKhachHang(), kw)
                            || contains(bh.getTenKhachHang(), kw)
                            || contains(bh.getMaDienThoai(), kw)
                            || contains(bh.getTenDienThoai(), kw)
                            || contains(bh.getLyDoLoi(), kw);
                })
                .collect(Collectors.toList());
    }

    public synchronized long countByStatus(String status) {
        return listBaoHanh.stream().filter(bh -> status.equals(bh.getTrangThai())).count();
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
