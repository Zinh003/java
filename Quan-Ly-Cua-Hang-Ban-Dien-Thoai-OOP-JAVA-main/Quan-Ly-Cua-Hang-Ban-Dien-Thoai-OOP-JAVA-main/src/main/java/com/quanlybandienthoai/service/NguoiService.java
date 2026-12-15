package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.KhachHang;
import com.quanlybandienthoai.entity.Nguoi;
import com.quanlybandienthoai.entity.NhanVien;
import com.quanlybandienthoai.entity.NhanVienBanHang;
import com.quanlybandienthoai.entity.NhanVienThuKho;
import com.quanlybandienthoai.entity.QuanLy;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class NguoiService {

    private static final String DB_FILE = "dbNguoi";

    private final DbStorageHelper storage;
    private final List<Nguoi> listNguoi = new ArrayList<>();

    public NguoiService(DbStorageHelper storage) {
        this.storage = storage;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.ShopData data = storage.load(DB_FILE, DbData.ShopData.class);
        listNguoi.clear();
        if (data != null && data.listNguoi != null && !data.listNguoi.isEmpty()) {
            listNguoi.addAll(data.listNguoi);
        } else {
            seedDefaultData();
            save();
        }
    }

    private void seedDefaultData() {
        listNguoi.add(new QuanLy("admin", "Quang Vinh", "TP.HCM", "8565", "08/08/1995", "Nam", "85659712", "admin", 25000000));
        listNguoi.add(new NhanVienBanHang("nam", "Huynh Ngoc Nam", "TP.HCM", "0901234567", "08/08/1998", "Nam", "231512", "123", 10000000));
        listNguoi.add(new NhanVienThuKho("vu", "Nguyen Vu", "Ha Noi", "0907654321", "08/08/1997", "Nam", "4325456", "123", 10000000));
        listNguoi.add(new KhachHang("minh", "Ly Minh", "TP.HCM", "091234234", "08/08/2000", "Nam", "354235", "123"));
        listNguoi.add(new KhachHang("sinh", "Duc Sinh", "Da Nang", "098761235", "12/03/2001", "Nam", "42343", "123"));
    }

    public synchronized void save() {
        DbData.ShopData data = new DbData.ShopData();
        data.listNguoi = new ArrayList<>(listNguoi);
        storage.save(data, DB_FILE);
    }

    public synchronized List<Nguoi> findAll() {
        return new ArrayList<>(listNguoi);
    }

    public synchronized List<KhachHang> findAllKhachHang() {
        return listNguoi.stream()
                .filter(KhachHang.class::isInstance)
                .map(KhachHang.class::cast)
                .collect(Collectors.toList());
    }

    public synchronized List<NhanVien> findAllNhanVien() {
        return listNguoi.stream()
                .filter(NhanVien.class::isInstance)
                .map(NhanVien.class::cast)
                .collect(Collectors.toList());
    }

    public synchronized List<NhanVien> findNhanVienByRole(String role) {
        return findAllNhanVien().stream()
                .filter(nv -> {
                    if ("NhanVienBanHang".equalsIgnoreCase(role)) {
                        return nv instanceof NhanVienBanHang;
                    }
                    if ("NhanVienThuKho".equalsIgnoreCase(role)) {
                        return nv instanceof NhanVienThuKho;
                    }
                    if ("QuanLy".equalsIgnoreCase(role)) {
                        return nv instanceof QuanLy;
                    }
                    return true;
                })
                .collect(Collectors.toList());
    }

    public synchronized Nguoi findById(String id) {
        if (id == null) {
            return null;
        }
        return listNguoi.stream()
                .filter(x -> id.equals(x.getId()))
                .findFirst()
                .orElse(null);
    }

    public synchronized Nguoi login(String id, String password) {
        if (id == null || password == null) {
            return null;
        }
        return listNguoi.stream()
                .filter(x -> id.equals(x.getId()) && password.equals(x.getPassword()))
                .findFirst()
                .orElse(null);
    }

    public synchronized void createKhachHang(String id, String hoTen, String diaChi, String sdt,
                                             String ngaySinh, String gioiTinh, String cmnd, String password) {
        if (findById(id) != null) {
            throw new IllegalArgumentException("ID tai khoan da ton tai: " + id);
        }
        listNguoi.add(new KhachHang(id, hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password));
        save();
    }

    public synchronized void createNhanVien(String chucVu, String id, String hoTen, String diaChi, String sdt,
                                            String ngaySinh, String gioiTinh, String cmnd, String password, int mucLuong) {
        if (findById(id) != null) {
            throw new IllegalArgumentException("ID tai khoan da ton tai: " + id);
        }
        NhanVien nv;
        if ("NhanVienThuKho".equalsIgnoreCase(chucVu)) {
            nv = new NhanVienThuKho(id, hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password, mucLuong);
        } else if ("QuanLy".equalsIgnoreCase(chucVu)) {
            nv = new QuanLy(id, hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password, mucLuong);
        } else {
            nv = new NhanVienBanHang(id, hoTen, diaChi, sdt, ngaySinh, gioiTinh, cmnd, password, mucLuong);
        }
        listNguoi.add(nv);
        save();
    }

    public synchronized void updateNguoi(String id, String hoTen, String diaChi, String sdt,
                                         String ngaySinh, String gioiTinh, String cmnd,
                                         String password, Integer mucLuong) {
        Nguoi nguoi = findById(id);
        if (nguoi == null) {
            throw new IllegalArgumentException("Khong tim thay tai khoan: " + id);
        }
        nguoi.setHoTen(hoTen);
        nguoi.setDiaChi(diaChi);
        nguoi.setSDT(sdt);
        nguoi.setNgaySinh(ngaySinh);
        nguoi.setGioiTinh(gioiTinh);
        nguoi.setCMND(cmnd);
        if (password != null && !password.isBlank()) {
            nguoi.setPassword(password);
        }
        if (nguoi instanceof NhanVien nv && mucLuong != null) {
            nv.setMucLuong(mucLuong);
        }
        save();
    }

    public synchronized boolean deleteById(String id) {
        Nguoi target = findById(id);
        if (target == null) {
            return false;
        }
        if (target instanceof QuanLy) {
            long adminCount = listNguoi.stream().filter(QuanLy.class::isInstance).count();
            if (adminCount <= 1) {
                throw new IllegalStateException("Khong the xoa tai khoan Quan ly duy nhat.");
            }
        }
        boolean removed = listNguoi.remove(target);
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<KhachHang> searchKhachHang(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAllKhachHang();
        }
        String kw = keyword.toLowerCase(Locale.ROOT).trim();
        return findAllKhachHang().stream()
                .filter(kh -> matchesKeyword(kh, kw))
                .collect(Collectors.toList());
    }

    public synchronized List<NhanVien> searchNhanVien(String keyword, String role) {
        List<NhanVien> base = (role == null || role.isBlank()) ? findAllNhanVien() : findNhanVienByRole(role);
        if (keyword == null || keyword.isBlank()) {
            return base;
        }
        String kw = keyword.toLowerCase(Locale.ROOT).trim();
        return base.stream()
                .filter(nv -> matchesKeyword(nv, kw))
                .collect(Collectors.toList());
    }

    private boolean matchesKeyword(Nguoi n, String kw) {
        return containsIgnoreCase(n.getId(), kw)
                || containsIgnoreCase(n.getHoTen(), kw)
                || containsIgnoreCase(n.getDiaChi(), kw)
                || containsIgnoreCase(n.getSDT(), kw)
                || containsIgnoreCase(n.getNgaySinh(), kw)
                || containsIgnoreCase(n.getGioiTinh(), kw)
                || containsIgnoreCase(n.getCMND(), kw)
                || containsIgnoreCase(n.getVaiTro(), kw);
    }

    private boolean containsIgnoreCase(String value, String kw) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(kw);
    }
}
