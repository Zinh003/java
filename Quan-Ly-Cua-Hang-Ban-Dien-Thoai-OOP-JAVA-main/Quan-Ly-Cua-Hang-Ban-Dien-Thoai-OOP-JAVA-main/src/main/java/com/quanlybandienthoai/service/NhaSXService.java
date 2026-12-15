package com.quanlybandienthoai.service;

import com.quanlybandienthoai.entity.NhaSX;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class NhaSXService {

    private static final String DB_FILE = "dbNSX";

    private final DbStorageHelper storage;
    private final List<NhaSX> listNSX = new ArrayList<>();
    private int count = 0;

    public NhaSXService(DbStorageHelper storage) {
        this.storage = storage;
    }

    @PostConstruct
    public synchronized void init() {
        DbData.DanhSachNSXData data = storage.load(DB_FILE, DbData.DanhSachNSXData.class);
        listNSX.clear();
        if (data != null && data.nsxArray != null) {
            listNSX.addAll(Arrays.asList(data.nsxArray));
            this.count = Math.max(data.count, listNSX.size());
        } else {
            seedDefaultData();
        }
        if (ensureExtraManufacturers()) {
            save();
        }
    }

    private void seedDefaultData() {
        listNSX.add(new NhaSX(nextId(), "Apple", "58495", "Cupertino", "Apple@email"));
        listNSX.add(new NhaSX(nextId(), "SamSung", "234", "Seoul", "SamSung@email"));
        listNSX.add(new NhaSX(nextId(), "Oppo", "32423", "Shenzhen", "Oppo@email"));
        listNSX.add(new NhaSX(nextId(), "Nokia", "7656", "Espoo", "Nokia@email"));
    }

    private boolean ensureExtraManufacturers() {
        boolean changed = false;
        String[][] extras = {
                {"Xiaomi", "19001122", "Beijing", "Xiaomi@email"},
                {"Dell", "19002233", "Texas", "Dell@email"},
                {"Asus", "19003344", "Taipei", "Asus@email"},
                {"Lenovo", "19004455", "Beijing", "Lenovo@email"},
                {"HP", "19005566", "California", "HP@email"}
        };
        for (String[] row : extras) {
            boolean exists = listNSX.stream().anyMatch(n -> row[0].equalsIgnoreCase(n.getTenNSX()));
            if (!exists) {
                listNSX.add(new NhaSX(nextId(), row[0], row[1], row[2], row[3]));
                changed = true;
            }
        }
        return changed;
    }

    public synchronized String nextId() {
        String id;
        do {
            count++;
            id = String.format("NSX%03d", count);
        } while (findById(id) != null);
        return id;
    }

    public synchronized void save() {
        DbData.DanhSachNSXData data = new DbData.DanhSachNSXData();
        data.nsxArray = listNSX.toArray(new NhaSX[0]);
        data.count = this.count;
        storage.save(data, DB_FILE);
    }

    public synchronized List<NhaSX> findAll() {
        return new ArrayList<>(listNSX);
    }

    public synchronized NhaSX findById(String maNSX) {
        if (maNSX == null) {
            return null;
        }
        return listNSX.stream()
                .filter(x -> maNSX.equals(x.getMaNSX()))
                .findFirst()
                .orElse(null);
    }

    public synchronized NhaSX add(String tenNSX, String sdtNSX, String diachiNSX, String emailNSX) {
        NhaSX nsx = new NhaSX(nextId(), tenNSX, sdtNSX, diachiNSX, emailNSX);
        listNSX.add(nsx);
        save();
        return nsx;
    }

    public synchronized void update(String maNSX, String tenNSX, String sdtNSX, String diachiNSX, String emailNSX) {
        NhaSX nsx = findById(maNSX);
        if (nsx == null) {
            throw new IllegalArgumentException("Khong tim thay NSX: " + maNSX);
        }
        nsx.setTenNSX(tenNSX);
        nsx.setSdtNSX(sdtNSX);
        nsx.setDiachiNSX(diachiNSX);
        nsx.setEmailNSX(emailNSX);
        save();
    }

    public synchronized boolean delete(String maNSX) {
        boolean removed = listNSX.removeIf(x -> maNSX.equals(x.getMaNSX()));
        if (removed) {
            save();
        }
        return removed;
    }

    public synchronized List<NhaSX> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }
        String kw = keyword.toLowerCase(Locale.ROOT).trim();
        return listNSX.stream()
                .filter(n -> contains(n.getMaNSX(), kw)
                        || contains(n.getTenNSX(), kw)
                        || contains(n.getSdtNSX(), kw)
                        || contains(n.getDiachiNSX(), kw)
                        || contains(n.getEmailNSX(), kw))
                .collect(Collectors.toList());
    }

    private boolean contains(String v, String kw) {
        return v != null && v.toLowerCase(Locale.ROOT).contains(kw);
    }
}
