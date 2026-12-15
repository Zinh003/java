package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.NhaCungCap;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class NhaCungCapService {

    private static final String DB_FILE = "dbNhaCungCap";

    private final DbStorageHelper storage;
    private final List<NhaCungCap> listNhaCungCap = new ArrayList<>();
    private int count = 0;

    public NhaCungCapService(DbStorageHelper storage) {
        this.storage = storage;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.DanhSachNhaCungCapData data = storage.load(DB_FILE, DbData.DanhSachNhaCungCapData.class);
        listNhaCungCap.clear();
        if (data != null && data.listNhaCungCap != null) {
            listNhaCungCap.addAll(data.listNhaCungCap);
            this.count = Math.max(data.count, listNhaCungCap.size());
        } else {
            seedDefaultData();
            save();
        }
    }

    private void seedDefaultData() {
        listNhaCungCap.add(new NhaCungCap("Meow", "TPHCM", "9045495", "Meow@email", nextId()));
        listNhaCungCap.add(new NhaCungCap("Fish", "Ha Noi", "549844", "Fish@email", nextId()));
    }

    public synchronized String nextId() {
        String id;
        do {
            count++;
            id = String.format("NCC%03d", count);
        } while (findById(id) != null);
        return id;
    }

    public synchronized void save() {
        DbData.DanhSachNhaCungCapData data = new DbData.DanhSachNhaCungCapData();
        data.listNhaCungCap = new ArrayList<>(listNhaCungCap);
        data.count = this.count;
        storage.save(data, DB_FILE);
    }

    public synchronized List<NhaCungCap> findAll() {
        return new ArrayList<>(listNhaCungCap);
    }

    public synchronized NhaCungCap findById(String maNCC) {
        if (maNCC == null) {
            return null;
        }
        return listNhaCungCap.stream()
                .filter(x -> maNCC.equals(x.getMaNCC()))
                .findFirst()
                .orElse(null);
    }

    public synchronized NhaCungCap add(String ten, String diaChi, String sdt, String email) {
        NhaCungCap ncc = new NhaCungCap(ten, diaChi, sdt, email, nextId());
        listNhaCungCap.add(ncc);
        save();
        return ncc;
    }

    public synchronized void update(String maNCC, String ten, String diaChi, String sdt, String email) {
        NhaCungCap ncc = findById(maNCC);
        if (ncc == null) {
            throw new IllegalArgumentException("Khong tim thay nha cung cap: " + maNCC);
        }
        ncc.setTen(ten);
        ncc.setDiaChi(diaChi);
        ncc.setSdt(sdt);
        ncc.setEmail(email);
        save();
    }

    public synchronized boolean delete(String maNCC) {
        boolean removed = listNhaCungCap.removeIf(x -> maNCC.equals(x.getMaNCC()));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<NhaCungCap> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }
        String kw = keyword.toLowerCase(Locale.ROOT).trim();
        return listNhaCungCap.stream()
                .filter(n -> contains(n.getMaNCC(), kw)
                        || contains(n.getTen(), kw)
                        || contains(n.getDiaChi(), kw)
                        || contains(n.getSdt(), kw)
                        || contains(n.getEmail(), kw))
                .collect(Collectors.toList());
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
