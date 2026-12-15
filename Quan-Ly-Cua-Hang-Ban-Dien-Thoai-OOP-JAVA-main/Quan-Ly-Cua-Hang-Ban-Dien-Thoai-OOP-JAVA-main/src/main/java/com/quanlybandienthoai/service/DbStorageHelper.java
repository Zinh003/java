package com.quanlybandienthoai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

@Component
public class DbStorageHelper {

    private static final String LEGACY_PREFIX = "QuanLyBanDienThoai.";
    private static final String ENTITY_PREFIX = "com.quanlybandienthoai.entity.";

    private static final Map<String, Class<?>> LEGACY_WRAPPER_MAP = Map.of(
            "QuanLyBanDienThoai.Shop", DbData.ShopData.class,
            "QuanLyBanDienThoai.DanhSachDT", DbData.DanhSachDTData.class,
            "QuanLyBanDienThoai.DanhSachNSX", DbData.DanhSachNSXData.class,
            "QuanLyBanDienThoai.DanhSachNhaCungCap", DbData.DanhSachNhaCungCapData.class,
            "QuanLyBanDienThoai.DanhSachHoaDon", DbData.DanhSachHoaDonData.class,
            "QuanLyBanDienThoai.DSPhieuNhap", DbData.DSPhieuNhapData.class,
            "QuanLyBanDienThoai.DSPhieuXuat", DbData.DSPhieuXuatData.class
    );

    private final Path dataDir;

    public DbStorageHelper(@Value("${app.data-dir:.}") String configuredDir) {
        Path base = Paths.get(configuredDir).toAbsolutePath().normalize();
        if (!Files.exists(base.resolve("dbDienThoai"))) {
            Path nested = base.resolve("Quan-Ly-Cua-Hang-Ban-Dien-Thoai-OOP-JAVA-main");
            if (Files.exists(nested.resolve("dbDienThoai"))) {
                base = nested;
            }
        }
        this.dataDir = base;
    }

    public Path resolveFile(String filename) {
        return dataDir.resolve(filename);
    }

    public synchronized <T> T load(String filename, Class<T> expectedType) {
        Path filePath = resolveFile(filename);
        if (!Files.exists(filePath)) {
            return null;
        }
        try (ObjectInputStream ois = new LegacyObjectInputStream(new FileInputStream(filePath.toFile()))) {
            Object obj = ois.readObject();
            if (expectedType.isInstance(obj)) {
                return expectedType.cast(obj);
            }
            return null;
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Khong the doc file du lieu: " + filePath, e);
        }
    }

    public synchronized void save(Object obj, String filename) {
        Path filePath = resolveFile(filename);
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath.toFile()))) {
                oos.writeObject(obj);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Khong the ghi file du lieu: " + filePath, e);
        }
    }

    private static class LegacyObjectInputStream extends ObjectInputStream {
        LegacyObjectInputStream(InputStream in) throws IOException {
            super(in);
        }

        @Override
        protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
            ObjectStreamClass desc = super.readClassDescriptor();
            Class<?> mapped = mapLegacyClass(desc.getName());
            if (mapped != null) {
                ObjectStreamClass localDesc = ObjectStreamClass.lookupAny(mapped);
                if (localDesc != null) {
                    return localDesc;
                }
            }
            return desc;
        }

        @Override
        protected Class<?> resolveClass(ObjectStreamClass desc) throws IOException, ClassNotFoundException {
            Class<?> mapped = mapLegacyClass(desc.getName());
            if (mapped != null) {
                return mapped;
            }
            return super.resolveClass(desc);
        }

        private Class<?> mapLegacyClass(String name) throws ClassNotFoundException {
            Class<?> wrapperClass = LEGACY_WRAPPER_MAP.get(name);
            if (wrapperClass != null) {
                return wrapperClass;
            }
            if (name.startsWith(LEGACY_PREFIX)) {
                String simpleName = name.substring(LEGACY_PREFIX.length());
                return Class.forName(ENTITY_PREFIX + simpleName);
            }
            if (name.startsWith("[L" + LEGACY_PREFIX) && name.endsWith(";")) {
                String simpleName = name.substring(("[L" + LEGACY_PREFIX).length(), name.length() - 1);
                Class<?> componentClass = Class.forName(ENTITY_PREFIX + simpleName);
                return Array.newInstance(componentClass, 0).getClass();
            }
            return null;
        }
    }
}
