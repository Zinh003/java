package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.ThuCu;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class ThuCuService {

    private static final String DB_FILE = "dbThuCu.txt";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("d/M/yyyy");

    private final DbStorageHelper storage;
    private final List<ThuCu> listThuCu = new ArrayList<>();
    private int count = 0;

    public ThuCuService(DbStorageHelper storage) {
        this.storage = storage;
    }

    @PostConstruct
    public synchronized void init() {
        Path filePath = storage.resolveFile(DB_FILE);
        listThuCu.clear();
        if (Files.exists(filePath)) {
            loadFromTextFile(filePath);
            boolean changed = false;
            for (ThuCu tc : listThuCu) {
                if (tc.getGiaThuMua() > 0 && tc.getGiaThuMua() < 100_000) {
                    tc.setGiaThuMua(tc.getGiaThuMua() * 1000);
                    changed = true;
                }
            }
            if (changed) {
                save();
            }
        } else {
            seedDefaultData();
            save();
        }
    }

    private void seedDefaultData() {
        listThuCu.add(new ThuCu(nextId(), "iPhone 12 Pro", "99%", 88, 8500000,
                ThuCu.TRANG_THAI_CHO_AP_DUNG, "", LocalDate.now().format(DATE_FMT), "Máy zin nguyên bản"));
        listThuCu.add(new ThuCu(nextId(), "Samsung Galaxy S21", "Trầy xước", 82, 5200000,
                ThuCu.TRANG_THAI_KHO_MAY_CU, "HD001", "12/12/2026", "Trầy nhẹ viền"));
    }

    private void loadFromTextFile(Path filePath) {
        try {
            List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
            for (String line : lines) {
                if (line == null || line.isBlank() || line.startsWith("#")) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length < 9) {
                    continue;
                }
                int pin = parseIntSafe(parts[3], 80);
                int gia = parseIntSafe(parts[4], 0);
                ThuCu tc = new ThuCu(
                        parts[0],
                        parts[1],
                        parts[2],
                        pin,
                        gia,
                        parts[5],
                        parts[6],
                        parts[7],
                        parts[8]
                );
                listThuCu.add(tc);
                updateCountFromId(tc.getMaThuCu());
            }
            this.count = Math.max(this.count, listThuCu.size());
        } catch (IOException e) {
            throw new IllegalStateException("Không thể đọc file " + filePath, e);
        }
    }

    public synchronized void save() {
        Path filePath = storage.resolveFile(DB_FILE);
        List<String> lines = new ArrayList<>();
        lines.add("# maThuCu|tenMay|ngoaiHinh|phanTramPin|giaThuMua|trangThai|maHoaDonApDung|ngayThuMua|ghiChu");
        for (ThuCu tc : listThuCu) {
            lines.add(String.join("|",
                    sanitize(tc.getMaThuCu()),
                    sanitize(tc.getTenMay()),
                    sanitize(tc.getNgoaiHinh()),
                    String.valueOf(tc.getPhanTramPin()),
                    String.valueOf(tc.getGiaThuMua()),
                    sanitize(tc.getTrangThai()),
                    sanitize(tc.getMaHoaDonApDung()),
                    sanitize(tc.getNgayThuMua()),
                    sanitize(tc.getGhiChu())
            ));
        }
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }
            Files.write(filePath, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("Không thể ghi file " + filePath, e);
        }
    }

    public synchronized String nextId() {
        String id;
        do {
            count++;
            id = String.format("TC%03d", count);
        } while (findById(id) != null);
        return id;
    }

    public synchronized List<ThuCu> findAll() {
        return new ArrayList<>(listThuCu);
    }

    public synchronized List<ThuCu> findAvailableForTradeIn() {
        return listThuCu.stream()
                .filter(tc -> ThuCu.TRANG_THAI_CHO_AP_DUNG.equals(tc.getTrangThai()))
                .collect(Collectors.toList());
    }

    public synchronized List<ThuCu> findOldStock() {
        return listThuCu.stream()
                .filter(tc -> ThuCu.TRANG_THAI_KHO_MAY_CU.equals(tc.getTrangThai()))
                .collect(Collectors.toList());
    }

    public synchronized ThuCu findById(String maThuCu) {
        if (maThuCu == null || maThuCu.isBlank()) {
            return null;
        }
        return listThuCu.stream()
                .filter(tc -> maThuCu.trim().equalsIgnoreCase(tc.getMaThuCu()))
                .findFirst()
                .orElse(null);
    }

    public synchronized ThuCu create(String tenMay, String ngoaiHinh, int phanTramPin, int giaThuMua, String ghiChu) {
        if (tenMay == null || tenMay.isBlank()) {
            throw new IllegalArgumentException("Tên máy cũ không được để trống.");
        }
        if (phanTramPin < 1 || phanTramPin > 100) {
            throw new IllegalArgumentException("% pin phải từ 1 đến 100.");
        }
        if (giaThuMua <= 0) {
            throw new IllegalArgumentException("Giá thu mua định giá phải > 0.");
        }
        ThuCu tc = new ThuCu(
                nextId(),
                tenMay.trim(),
                ngoaiHinh,
                phanTramPin,
                giaThuMua,
                ThuCu.TRANG_THAI_CHO_AP_DUNG,
                "",
                LocalDate.now().format(DATE_FMT),
                ghiChu == null ? "" : ghiChu.trim()
        );
        listThuCu.add(tc);
        save();
        return tc;
    }

    public synchronized void update(String maThuCu, String tenMay, String ngoaiHinh,
                                    int phanTramPin, int giaThuMua, String ghiChu) {
        ThuCu tc = findById(maThuCu);
        if (tc == null) {
            throw new IllegalArgumentException("Không tìm thấy máy thu cũ: " + maThuCu);
        }
        if (phanTramPin < 1 || phanTramPin > 100) {
            throw new IllegalArgumentException("% pin phải từ 1 đến 100.");
        }
        if (giaThuMua <= 0) {
            throw new IllegalArgumentException("Giá thu mua phải > 0.");
        }
        tc.setTenMay(tenMay.trim());
        tc.setNgoaiHinh(ngoaiHinh);
        tc.setPhanTramPin(phanTramPin);
        tc.setGiaThuMua(giaThuMua);
        tc.setGhiChu(ghiChu == null ? "" : ghiChu.trim());
        save();
    }

    public synchronized void markAppliedToInvoice(String maThuCu, String maHoaDon) {
        ThuCu tc = findById(maThuCu);
        if (tc == null) {
            throw new IllegalArgumentException("Không tìm thấy mã thu cũ: " + maThuCu);
        }
        if (!ThuCu.TRANG_THAI_CHO_AP_DUNG.equals(tc.getTrangThai())) {
            throw new IllegalStateException("Máy cũ " + maThuCu + " đã được áp dụng hoặc đã nhập kho máy cũ.");
        }
        tc.setTrangThai(ThuCu.TRANG_THAI_KHO_MAY_CU);
        tc.setMaHoaDonApDung(maHoaDon);
        save();
    }

    public synchronized boolean delete(String maThuCu) {
        boolean removed = listThuCu.removeIf(tc -> maThuCu.equalsIgnoreCase(tc.getMaThuCu()));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<ThuCu> search(String keyword, String trangThai) {
        String kw = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT).trim();
        return listThuCu.stream()
                .filter(tc -> {
                    if (trangThai != null && !trangThai.isBlank() && !trangThai.equals(tc.getTrangThai())) {
                        return false;
                    }
                    if (kw.isEmpty()) {
                        return true;
                    }
                    return contains(tc.getMaThuCu(), kw)
                            || contains(tc.getTenMay(), kw)
                            || contains(tc.getNgoaiHinh(), kw)
                            || contains(tc.getMaHoaDonApDung(), kw)
                            || contains(tc.getGhiChu(), kw);
                })
                .collect(Collectors.toList());
    }

    public synchronized long getTotalTradeInValue() {
        return listThuCu.stream().mapToLong(ThuCu::getGiaThuMua).sum();
    }

    private String sanitize(String v) {
        if (v == null) {
            return "";
        }
        return v.replace("|", "/").replace("\r", " ").replace("\n", " ").trim();
    }

    private void updateCountFromId(String id) {
        if (id != null && id.startsWith("TC")) {
            try {
                int num = Integer.parseInt(id.substring(2));
                if (num > this.count) {
                    this.count = num;
                }
            } catch (NumberFormatException ignored) {
            }
        }
    }

    private int parseIntSafe(String raw, int fallback) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
