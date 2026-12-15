package com.quanlybandienthoai.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DSChiTietPhieu implements Serializable {
    private static final long serialVersionUID = -2208960071460623769L;

    private ChiTietPhieu[] chiTietPhieus;
    private int index;
    private int capacity;

    public DSChiTietPhieu() {
        this.index = 0;
        this.capacity = 2;
        this.chiTietPhieus = new ChiTietPhieu[capacity];
    }

    public boolean empty() {
        return index == 0;
    }

    public void add(ChiTietPhieu obj) {
        if (index + 1 > capacity) {
            reSizeArray();
        }
        chiTietPhieus[index] = obj;
        index++;
    }

    public boolean remove(String id) {
        int z = -1;
        for (int i = 0; i < index; i++) {
            if (chiTietPhieus[i].getIDDienThoai().equals(id)) {
                z = i;
                break;
            }
        }
        if (z == -1) {
            return false;
        }
        index--;
        for (int j = z; j < index; j++) {
            chiTietPhieus[j] = chiTietPhieus[j + 1];
        }
        chiTietPhieus[index] = null;
        return true;
    }

    public ChiTietPhieu search(String id) {
        for (int i = 0; i < index; i++) {
            if (chiTietPhieus[i].getIDDienThoai().equals(id)) {
                return chiTietPhieus[i];
            }
        }
        return null;
    }

    public DSChiTietPhieu searchSoLuong(int soLuong) {
        DSChiTietPhieu searchArr = new DSChiTietPhieu();
        for (int i = 0; i < index; i++) {
            if (chiTietPhieus[i].getSoLuong() == soLuong) {
                searchArr.add(chiTietPhieus[i]);
            }
        }
        return searchArr;
    }

    public DSChiTietPhieu searchDonGia(int donGia) {
        DSChiTietPhieu searchArr = new DSChiTietPhieu();
        for (int i = 0; i < index; i++) {
            if (chiTietPhieus[i].getDonGia() == donGia) {
                searchArr.add(chiTietPhieus[i]);
            }
        }
        return searchArr;
    }

    public int tinhTongTien() {
        int sum = 0;
        for (int i = 0; i < index; i++) {
            sum += chiTietPhieus[i].getDonGia() * chiTietPhieus[i].getSoLuong();
        }
        return sum;
    }

    public List<ChiTietPhieu> getChiTietList() {
        List<ChiTietPhieu> list = new ArrayList<>();
        for (int i = 0; i < index; i++) {
            if (chiTietPhieus[i] != null) {
                list.add(chiTietPhieus[i]);
            }
        }
        return list;
    }

    private void reSizeArray() {
        capacity = capacity * 2;
        chiTietPhieus = Arrays.copyOf(chiTietPhieus, capacity);
    }

    public ChiTietPhieu[] getChiTietPhieus() {
        return chiTietPhieus;
    }

    public void setChiTietPhieus(ChiTietPhieu[] chiTietPhieus) {
        this.chiTietPhieus = chiTietPhieus;
    }

    public int getSize() {
        return index;
    }

    public int getCapacity() {
        return capacity;
    }
}
