package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.Apple;
import com.quanlybandienthoai.entity.DienThoai;
import com.quanlybandienthoai.entity.Laptop;
import com.quanlybandienthoai.entity.Nokia;
import com.quanlybandienthoai.entity.Oppo;
import com.quanlybandienthoai.entity.Samsung;
import com.quanlybandienthoai.entity.Xiaomi;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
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
        boolean changed = false;
        if (data != null && data.listDT != null) {
            listDT.addAll(Arrays.asList(data.listDT));
            this.count = Math.max(data.count, listDT.size());
        } else {
            seedLegacyDefaultData();
            changed = true;
        }
        if (normalizeExistingProducts()) {
            changed = true;
        }
        if (seedCatalogPhonesAndLaptops()) {
            changed = true;
        }
        if (changed) {
            save();
        }
    }

    private void seedLegacyDefaultData() {
        listDT.add(new Apple(nextId(), "Iphone X", "NSX001", "Pink", 8990000, "10", "Meow", 20));
        listDT.add(new Samsung(nextId(), "SamSung Galaxy", "NSX002", "Blue", 12500000, "10", "Fish", 25));
        listDT.add(new Oppo(nextId(), "Oppo A95", "NSX003", "Red", 5490000, "10", "Fish", 30));
        listDT.add(new Nokia(nextId(), "Nokia G10", "NSX004", "Black", 2490000, "10", "Meow", 40));
        listDT.add(new Apple(nextId(), "Iphone Xs Max", "NSX001", "Purple", 10990000, "11", "Meow", 18));
    }

    private boolean normalizeExistingProducts() {
        boolean changed = false;
        for (DienThoai dt : listDT) {
            if (dt.getLoaiSanPham() == null || dt.getLoaiSanPham().isBlank()) {
                dt.setLoaiSanPham(dt instanceof Laptop ? DienThoai.LOAI_LAPTOP : DienThoai.LOAI_DIEN_THOAI);
                changed = true;
            }
            if (dt.getGiathanh() > 0 && dt.getGiathanh() < 100_000) {
                dt.setGiathanh(dt.getGiathanh() * 1000);
                changed = true;
            }
            // Chuan hoa ten san pham tu ban truoc sang dung danh muc moi
            if ("iPhone 16 Pro".equalsIgnoreCase(dt.getTenDienThoai())) {
                dt.setTenDienThoai("iPhone 16 Pro Max");
                changed = true;
            } else if ("Samsung Z Fold 6".equalsIgnoreCase(dt.getTenDienThoai())) {
                dt.setTenDienThoai("Samsung Galaxy Z Fold6");
                changed = true;
            } else if ("MacBook Air M3".equalsIgnoreCase(dt.getTenDienThoai())) {
                dt.setTenDienThoai("MacBook Air M3 13 inch");
                changed = true;
            }

            if (dt.getImageUrl() == null || dt.getImageUrl().isBlank() || dt.getImageUrl().endsWith(".svg")) {
                dt.setImageUrl(defaultImageForLegacy(dt));
                changed = true;
            }
            if (dt.getCauHinh() == null || dt.getCauHinh().isBlank()) {
                dt.setCauHinh(dt.getEffectiveCauHinh());
                changed = true;
            }
            if (dt.getGiaNhap() <= 0 || dt.getGiaNhap() < 100_000) {
                dt.setGiaNhap(dt.getEffectiveGiaNhap());
                changed = true;
            }
            if (dt.getGiaNiemYet() <= dt.getGiathanh()) {
                dt.setGiaNiemYet(dt.getEffectiveGiaNiemYet());
                changed = true;
            }
        }
        return changed;
    }

    private String defaultImageForLegacy(DienThoai dt) {
        String name = dt.getTenDienThoai() != null ? dt.getTenDienThoai().toLowerCase(Locale.ROOT) : "";
        if (name.contains("16 pro")) {
            return "/images/products/iphone-16-pro-max.png";
        }
        if (name.contains("iphone 15 pro")) {
            return "/images/products/iphone-15-pro-max.jpg";
        }
        if (name.contains("iphone")) {
            return "/images/products/iphone-15.png";
        }
        if (name.contains("fold")) {
            return "/images/products/galaxy-z-fold-6.jpg";
        }
        if (name.contains("samsung")) {
            return "/images/products/galaxy-s24-ultra.jpg";
        }
        if (name.contains("xiaomi")) {
            return "/images/products/xiaomi-14-ultra.jpg";
        }
        if (name.contains("oppo")) {
            return "/images/products/oppo-find-x7.jpg";
        }
        if (name.contains("nokia")) {
            return "/images/products/nokia-g42.jpg";
        }
        if (name.contains("macbook air")) {
            return "/images/products/macbook-air-m3.jpg";
        }
        if (name.contains("macbook pro")) {
            return "/images/products/macbook-pro-14-m3.jpg";
        }
        if (name.contains("rog")) {
            return "/images/products/asus-rog-strix-g16.jpg";
        }
        if (name.contains("xps")) {
            return "/images/products/dell-xps-13.png";
        }
        if (name.contains("thinkpad")) {
            return "/images/products/thinkpad-x1-carbon.png";
        }
        if (name.contains("pavilion")) {
            return "/images/products/hp-pavilion-15.png";
        }
        return dt.getFallbackImageUrl();
    }

    private boolean seedCatalogPhonesAndLaptops() {
        boolean changed = false;

        // 8 Dien thoai theo gia ban le VN (CellphoneS / TGDD) & gia nhap thap hon 17-18%
        changed |= upsertCatalogItem("DienThoai", "Apple", "iPhone 16 Pro Max", "NSX001", "Titan Sa Mạc",
                34990000, 28900000, 37990000, "16", "Meow", 32,
                "IOS", "/images/products/iphone-16-pro-max.png", "6.9\" Super Retina • A18 Pro • 256GB");
        changed |= upsertCatalogItem("DienThoai", "Apple", "iPhone 15 Pro Max", "NSX001", "Titan Tự Nhiên",
                29490000, 24200000, 32490000, "15", "Meow", 35,
                "IOS", "/images/products/iphone-15-pro-max.jpg", "6.7\" 120Hz • A17 Pro • 256GB");
        changed |= upsertCatalogItem("DienThoai", "Apple", "iPhone 15", "NSX001", "Hồng Pastel",
                19690000, 16200000, 21490000, "15", "Meow", 42,
                "IOS", "/images/products/iphone-15.png", "6.1\" Dynamic Island • A16 Bionic • 128GB");
        changed |= upsertCatalogItem("DienThoai", "Samsung", "Samsung Galaxy S24 Ultra", "NSX002", "Xám Titan",
                27990000, 22900000, 30990000, "S24", "Fish", 30,
                "ANDROID", "/images/products/galaxy-s24-ultra.jpg", "Snapdragon 8 Gen 3 • 12GB/256GB • S-Pen");
        changed |= upsertCatalogItem("DienThoai", "Samsung", "Samsung Galaxy Z Fold6", "NSX002", "Bạc Shadow",
                39990000, 32900000, 43990000, "Fold 6", "Fish", 18,
                "ANDROID", "/images/products/galaxy-z-fold-6.jpg", "Màn gập 7.6\" • 12GB/512GB • Galaxy AI");
        changed |= upsertCatalogItem("DienThoai", "Xiaomi", "Xiaomi 14 Ultra", "NSX005", "Đen",
                24990000, 20500000, 27490000, "14", "Fish", 25,
                "ANDROID", "/images/products/xiaomi-14-ultra.jpg", "Leica Summilux • 16GB/512GB • Sạc 90W");
        changed |= upsertCatalogItem("DienThoai", "Oppo", "OPPO Find X7", "NSX003", "Xanh Đại Dương",
                17990000, 14800000, 19490000, "X7", "Fish", 28,
                "ANDROID", "/images/products/oppo-find-x7.jpg", "Dimensity 9300 • 12GB/256GB • Hasselblad");
        changed |= upsertCatalogItem("DienThoai", "Nokia", "Nokia G42", "NSX004", "Tím Lavender",
                3490000, 2850000, 3890000, "G42", "Meow", 50,
                "ANDROID", "/images/products/nokia-g42.jpg", "Snapdragon 480+ 5G • 6GB/128GB • Pin 5000mAh");

        // 6 Laptop theo gia ban le VN & gia nhap thap hon 17-18%
        changed |= upsertCatalogItem("Laptop", "Apple", "MacBook Air M3 13 inch", "NSX001", "Midnight",
                26990000, 22400000, 28990000, "M3", "Meow", 22,
                "macOS", "/images/products/macbook-air-m3.jpg", "Apple M3 • 16GB RAM • 256GB SSD • 13.6\"");
        changed |= upsertCatalogItem("Laptop", "Apple", "MacBook Pro 14 M3", "NSX001", "Đen Không Gian",
                37990000, 31500000, 40990000, "M3 Pro", "Meow", 15,
                "macOS", "/images/products/macbook-pro-14-m3.jpg", "Apple M3 • 16GB RAM • 512GB SSD • 120Hz");
        changed |= upsertCatalogItem("Laptop", "Asus", "ASUS ROG Strix G16", "NSX007", "Xám Eclipse",
                32490000, 26800000, 35490000, "G614", "Fish", 14,
                "Windows 11", "/images/products/asus-rog-strix-g16.jpg", "Core i7-13650HX • RTX 4060 • 16GB • 165Hz");
        changed |= upsertCatalogItem("Laptop", "Dell", "Dell XPS 13", "NSX006", "Bạc Platinum",
                35990000, 29800000, 38990000, "9340", "Fish", 16,
                "Windows 11", "/images/products/dell-xps-13.png", "Core Ultra 7 • 16GB RAM • 512GB SSD • 13.4\" 3K");
        changed |= upsertCatalogItem("Laptop", "Lenovo", "Lenovo ThinkPad X1 Carbon", "NSX008", "Đen Carbon",
                38500000, 31800000, 41900000, "Gen 12", "Meow", 12,
                "Windows 11", "/images/products/thinkpad-x1-carbon.png", "Core Ultra 7 • 32GB RAM • 1TB SSD • 1.09kg");
        changed |= upsertCatalogItem("Laptop", "HP", "HP Pavilion 15", "NSX009", "Bạc Tự Nhiên",
                16490000, 13600000, 17990000, "15-eg3", "Fish", 26,
                "Windows 11", "/images/products/hp-pavilion-15.png", "Core i5-1335U • 16GB RAM • 512GB SSD • 15.6\" FHD");

        return changed;
    }

    private boolean upsertCatalogItem(String loaiSanPham, String loaiHang, String tenSanPham, String maNSX,
                                      String color, int giaBan, int giaNhap, int giaNiemYet, String theHe,
                                      String maNCC, int soLuongDefault, String heDieuHanh,
                                      String imageUrl, String cauHinh) {
        DienThoai existing = listDT.stream()
                .filter(d -> tenSanPham.equalsIgnoreCase(d.getTenDienThoai()))
                .findFirst()
                .orElse(null);
        if (existing != null) {
            boolean updated = false;
            if (!tenSanPham.equals(existing.getTenDienThoai())) {
                existing.setTenDienThoai(tenSanPham);
                updated = true;
            }
            if (existing.getGiathanh() != giaBan) {
                existing.setGiathanh(giaBan);
                updated = true;
            }
            if (existing.getGiaNhap() != giaNhap) {
                existing.setGiaNhap(giaNhap);
                updated = true;
            }
            if (existing.getGiaNiemYet() != giaNiemYet) {
                existing.setGiaNiemYet(giaNiemYet);
                updated = true;
            }
            if (!imageUrl.equals(existing.getImageUrl())) {
                existing.setImageUrl(imageUrl);
                updated = true;
            }
            if (!cauHinh.equals(existing.getCauHinh())) {
                existing.setCauHinh(cauHinh);
                updated = true;
            }
            return updated;
        }
        DienThoai dt = instantiateDevice(loaiSanPham, loaiHang, nextId(), tenSanPham, maNSX, color,
                giaBan, giaNhap, giaNiemYet, theHe, maNCC, soLuongDefault, heDieuHanh, imageUrl, cauHinh);
        listDT.add(dt);
        return true;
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

    public synchronized List<String> findAllBrands() {
        Set<String> brands = new LinkedHashSet<>();
        for (DienThoai dt : listDT) {
            if (dt.getLoaiHang() != null && !dt.getLoaiHang().isBlank()) {
                brands.add(dt.getLoaiHang());
            }
        }
        return new ArrayList<>(brands);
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

    public synchronized DienThoai add(String loaiSanPham, String loaiHang, String tenDienThoai, String maNSX,
                                      String color, int giathanh, int giaNhap, int giaNiemYet, String theHe,
                                      String maNhaCungCap, int soLuong,
                                      String heDieuHanh, String imageUrl, String cauHinh) {
        String id = nextId();
        DienThoai dt = instantiateDevice(loaiSanPham, loaiHang, id, tenDienThoai, maNSX, color,
                giathanh, giaNhap, giaNiemYet, theHe, maNhaCungCap, soLuong, heDieuHanh, imageUrl, cauHinh);
        listDT.add(dt);
        save();
        return dt;
    }

    public synchronized void update(String maDienThoai, String loaiSanPham, String loaiHang,
                                    String tenDienThoai, String maNSX, String color,
                                    int giathanh, int giaNhap, int giaNiemYet,
                                    String theHe, String maNhaCungCap, int soLuong,
                                    String heDieuHanh, String imageUrl, String cauHinh) {
        int idx = -1;
        for (int i = 0; i < listDT.size(); i++) {
            if (maDienThoai.equals(listDT.get(i).getMaDienThoai())) {
                idx = i;
                break;
            }
        }
        if (idx == -1) {
            throw new IllegalArgumentException("Khong tim thay san pham: " + maDienThoai);
        }
        DienThoai existing = listDT.get(idx);
        String finalImg = (imageUrl != null && !imageUrl.isBlank()) ? imageUrl.trim() : existing.getImageUrl();
        String finalSpec = (cauHinh != null && !cauHinh.isBlank()) ? cauHinh.trim() : existing.getCauHinh();
        DienThoai updated = instantiateDevice(loaiSanPham, loaiHang, maDienThoai, tenDienThoai, maNSX, color,
                giathanh, giaNhap, giaNiemYet, theHe, maNhaCungCap, soLuong, heDieuHanh, finalImg, finalSpec);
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
        return search(keyword, null, loaiHang);
    }

    public synchronized List<DienThoai> search(String keyword, String loaiSanPham, String loaiHang) {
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
                    if (loaiSanPham != null && !loaiSanPham.isBlank()
                            && !dt.getEffectiveLoaiSanPham().equalsIgnoreCase(loaiSanPham)) {
                        return false;
                    }
                    if (loaiHang != null && !loaiHang.isBlank()
                            && !dt.getLoaiHang().equalsIgnoreCase(loaiHang)) {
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
                            || contains(dt.getCauHinh(), kw)
                            || contains(dt.getLoaiSanPhamLabel(), kw)
                            || (exactPrice != null && dt.getGiathanh() == exactPrice);
                })
                .collect(Collectors.toList());
    }

    public synchronized int getTotalStock() {
        return listDT.stream().mapToInt(DienThoai::getSoLuong).sum();
    }

    private DienThoai instantiateDevice(String loaiSanPham, String loaiHang, String id, String tenDienThoai,
                                      String maNSX, String color, int giathanh, int giaNhap, int giaNiemYet,
                                      String theHe, String maNhaCungCap, int soLuong,
                                      String heDieuHanh, String imageUrl, String cauHinh) {
        DienThoai dt;
        if (DienThoai.LOAI_LAPTOP.equalsIgnoreCase(loaiSanPham)) {
            String os = (heDieuHanh != null && !heDieuHanh.isBlank())
                    ? heDieuHanh
                    : ("Apple".equalsIgnoreCase(loaiHang) ? "macOS" : "Windows 11");
            dt = new Laptop(id, tenDienThoai, loaiHang, maNSX, color, giathanh, theHe,
                    maNhaCungCap, soLuong, os, imageUrl, cauHinh);
        } else {
            String brand = loaiHang == null ? "" : loaiHang.trim().toLowerCase(Locale.ROOT);
            dt = switch (brand) {
                case "apple" -> new Apple(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
                case "oppo" -> new Oppo(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
                case "nokia" -> new Nokia(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
                case "xiaomi" -> new Xiaomi(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
                default -> new Samsung(id, tenDienThoai, maNSX, color, giathanh, theHe, maNhaCungCap, soLuong);
            };
            dt.setLoaiSanPham(DienThoai.LOAI_DIEN_THOAI);
            if (heDieuHanh != null && !heDieuHanh.isBlank()) {
                dt.setHeDieuHanh(heDieuHanh);
            }
            if (imageUrl != null && !imageUrl.isBlank()) {
                dt.setImageUrl(imageUrl.trim());
            }
            if (cauHinh != null && !cauHinh.isBlank()) {
                dt.setCauHinh(cauHinh.trim());
            }
        }
        dt.setGiaNhap(giaNhap > 0 ? giaNhap : dt.getEffectiveGiaNhap());
        dt.setGiaNiemYet(giaNiemYet > giathanh ? giaNiemYet : dt.getEffectiveGiaNiemYet());
        return dt;
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
