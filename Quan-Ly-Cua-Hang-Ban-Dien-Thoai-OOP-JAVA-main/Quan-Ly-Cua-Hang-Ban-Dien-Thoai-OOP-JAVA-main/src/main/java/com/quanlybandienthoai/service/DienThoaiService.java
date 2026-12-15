package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.Apple;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.Nokia;
import com.quanlybandienthoai.entity.Oppo;
import com.quanlybandienthoai.entity.Samsung;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class DienThoaiService {

    private static final String DB_FILE = "dbDienThoai";

    private final DbStorageHelper storage;
    private final List<DienThoai> listDT = new ArrayList<>();
    private int count = 0;

    public DienThoaiService(DbStorageHelper storage) {
        this.storage = storage;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.DanhSachDTData data = storage.load(DB_FILE, DbData.DanhSachDTData.class);
        listDT.clear();
        if (data != null && data.listDT != null) {
            listDT.addAll(Arrays.asList(data.listDT));
            this.count = Math.max(data.count, listDT.size());
        } else {
            seedDefaultData();
            save();
        }
    }

    private void seedDefaultData() {
        listDT.add(new Apple(nextId(), "Iphone X", "NSX001", "Pink", 15200, "10", "Meow", 200));
        listDT.add(new Samsung(nextId(), "SamSung Galaxy", "NSX002", "Blue", 12500, "10", "Fish", 150));
        listDT.add(new Oppo(nextId(), "Oppo A95", "NSX003", "Red", 9640, "10", "Fish", 120));
        listDT.add(new Nokia(nextId(), "Nokia G10", "NSX004", "Black", 7840, "10", "Meow", 80));
        listDT.add(new Apple(nextId(), "Iphone Xs Max", "NSX001", "Purple", 21000, "11", "Meow", 100));
    }

    public synchronized String nextId() {
        String id;
        do {
            count++;
            id = String.format("DT%03d", count);
        } while (findById(id) != null);
        return id;
    }

    public synchronized void save() {
        DbData.DanhSachDTData data = new DbData.DanhSachDTData();
        data.listDT = listDT.toArray(new DienThoai[0]);
        data.count = this.count;
        storage.save(data, DB_FILE);
    }

    public synchronized List<DienThoai> findAll() {
        return new ArrayList<>(listDT);
    }

    public synchronized DienThoai findById(String maDienThoai) {
        if (maDienThoai == null) {
            return null;
        }
        return listDT.stream()
                .filter(dt -> maDienThoai.equals(dt.getMaDienThoai()))
                .findFirst()
                .orElse(null);
    }

    public synchronized DienThoai add(String loaiHang, String tenDienThoai, String maNSX,
                                      String color, int giathanh, String theHe,
                                      String maNhaCungCap, int soLuong) {
        String id = nextId();
        DienThoai dt = instantiateByBrand(loaiHang, id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
        listDT.add(dt);
        save();
        return dt;
    }

    public synchronized void update(String maDienThoai, String loaiHang, String tenDienThoai, String maNSX,
                                    String color, int giathanh, String theHe,
                                    String maNhaCungCap, int soLuong) {
        int idx = -1;
        for (int i = 0; i < listDT.size(); i++) {
            if (maDienThoai.equals(listDT.get(i).getMaDienThoai())) {
                idx = i;
                break;
            }
        }
        if (idx == -1) {
            throw new IllegalArgumentException("Khong tim thay dien thoai: " + maDienThoai);
        }
        DienThoai updated = instantiateByBrand(loaiHang, maDienThoai, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
        listDT.set(idx, updated);
        save();
    }

    public synchronized boolean delete(String maDienThoai) {
        boolean removed = listDT.removeIf(dt -> maDienThoai.equals(dt.getMaDienThoai()));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<DienThoai> search(String keyword, String loaiHang) {
        String kw = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT).trim();
        Integer priceFilter = null;
        if (!kw.isEmpty()) {
            try {
                priceFilter = Integer.parseInt(kw);
            } catch (NumberFormatException ignored) {
            }
        }
        final Integer exactPrice = priceFilter;

        return listDT.stream()
                .filter(dt -> {
                    if (loaiHang != null && !loaiHang.isBlank() && !dt.getLoaiHang().equalsIgnoreCase(loaiHang)) {
                        return false;
                    }
                    if (kw.isEmpty()) {
                        return true;
                    }
                    return contains(dt.getMaDienThoai(), kw)
                            || contains(dt.getTenDienThoai(), kw)
                            || contains(dt.getMaNSX(), kw)
                            || contains(dt.getColor(), kw)
                            || contains(dt.getTheHe(), kw)
                            || contains(dt.getMaNhaCungCap(), kw)
                            || contains(dt.getHeDieuHanh(), kw)
                            || contains(dt.getLoaiHang(), kw)
                            || (exactPrice != null && dt.getGiathanh() == exactPrice);
                })
                .collect(Collectors.toList());
    }

    public synchronized int getTotalStock() {
        return listDT.stream().mapToInt(DienThoai::getSoLuong).sum();
    }

    private DienThoai instantiateByBrand(String loaiHang, String id, String tenDienThoai, String maNSX,
                                           String color, int giathanh, String theHe,
                                           String maNhaCungCap, int soLuong) {
        String brand = loaiHang == null ? "" : loaiHang.trim().toLowerCase(Locale.ROOT);
        return switch (brand) {
            case "apple" -> new Apple(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
            case "oppo" -> new Oppo(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
            case "nokia" -> new Nokia(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
            default -> new Samsung(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
        };
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
