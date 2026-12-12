									 package QuanLyBanDienThoai;
									//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 
import java.io.*;
import java.util.ArrayList;

public class DSPhieuNhap implements Serializable, DanhSach{
    private ArrayList<PhieuNhap> dsPhieuNhap;
    private int count = 0;

    public DSPhieuNhap(DanhSachDT danhSachDT) {
        dsPhieuNhap = new ArrayList<>();
        DienThoai dt1 = danhSachDT.getListDT()[0];
        DienThoai dt2 = danhSachDT.getListDT()[1];
        DienThoai dt3 = danhSachDT.getListDT()[2];

        DSChiTietPhieu ct1 = new DSChiTietPhieu();
        ct1.add(new ChiTietPhieu(dt1.getmaDienThoai(), 5, dt1.getgiathanh()));
        dsPhieuNhap.add(new PhieuNhap(getID(), "23/8/2020", "NCC001", "vu", ct1, ct1.tinhTongTien()));

        DSChiTietPhieu ct2 = new DSChiTietPhieu();
        ct2.add(new ChiTietPhieu(dt2.getmaDienThoai(), 6, dt2.getgiathanh()));
        ct2.add(new ChiTietPhieu(dt2.getmaDienThoai(), 9, dt3.getgiathanh()));
        dsPhieuNhap.add(new PhieuNhap(getID(), "8/8/2021", "NCC001", "vu", ct2, ct2.tinhTongTien()));
    }

    public String getID() {
        count++;
        int a = count;
        String str = Integer.toString(a);
        while(str.length() != 3)
            str = "0" + str;
        str = "PN" + str;
        return str;
    }

    //┘ └ ┌ ┐ ├ ┤ ┴ ┬ ┼ │ ─
    public void xuatTieuDe() {
        System.out.printf("┌%-16s┬%-16s┬%-16s┬%-16s┬%-16s┐\n",
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 16),
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 16),
                Lib.repeatStr("─", 16));
        System.out.printf("│%-16s│%-16s│%-16s│%-16s│%-16s│\n", "ID phieu", "Date", "Tong tien", "ID nhan vien", "ID nha cung cap");
        System.out.printf("├%-16s┼%-16s┼%-16s┼%-16s┼%-16s┤\n",
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 16),
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 16),
                Lib.repeatStr("─", 16));
    }

    public void xuatDS() {
        if (!dsPhieuNhap.isEmpty()) {
            for (PhieuNhap phieuNhap : dsPhieuNhap) {
                phieuNhap.inPhieu();
            }
        } else {
            Lib.printError("Danh sach phieu dang rong");
        }
    }

    public void xemChiTietPhieu(){
        if(dsPhieuNhap.isEmpty())
            Lib.printError("Danh sach dang rong");
        else
        {
            String id = Lib.takeStringInput("Nhap ID phieu can xem chi tiet: ");
            Phieu obj = timKiemTheoIDPhieu(id);
            if(obj == null)
            {
                Lib.printError("Khong co ID do trong danh sach");
                return;
            }
            obj.xemChiTietPhieu();
        }
    }

    public Phieu timKiemTheoIDPhieu(String id) {
        return dsPhieuNhap.stream().filter(x -> x.getIDPhieu().equals(id)).findFirst().orElse(null);
    }

    public void xoaPhieu() {
        if (dsPhieuNhap.isEmpty()) {
            Lib.printError("Danh sach phieu dang rong");
            return;
        }

        String idPhieu = Lib.takeStringInput("Nhap vao id phieu can xoa: ");
        PhieuNhap phieu = dsPhieuNhap.stream()
                .filter(x -> x.getIDPhieu().equals(idPhieu))
                .findAny()
                .orElse(null);
        if (phieu == null)
            Lib.printError("Khong co ma phieu do trong danh sach");
        else {
            dsPhieuNhap.remove(phieu);
            Lib.printMessage("Xoa phieu thanh cong");
        }
    }

    private void timKiemTrongBang(){
        String tuKhoa = Lib.takeStringInput("Nhap tu khoa can tim: ");
        ArrayList<PhieuNhap> filter = new ArrayList<>();
        int tongTien = 0;

        for (PhieuNhap phieuNhap : dsPhieuNhap)
        {
            try{tongTien = Integer.parseInt(tuKhoa);}
            catch (NumberFormatException ignored){}

            boolean check = Lib.subStrInStrIgnoreCase(phieuNhap.getIDNhaCungCap(), tuKhoa) ||
                            Lib.subStrInStrIgnoreCase(phieuNhap.getDate(), tuKhoa) ||
                            Lib.subStrInStrIgnoreCase(phieuNhap.getIDNhanVien(), tuKhoa) ||
                            phieuNhap.getSumMoney() == tongTien;
            if(check)
                filter.add(phieuNhap);
        }

        System.out.println(Lib.toBlueText("Ket qua tim kiem theo tu khoa: ")  + Lib.toGreenText(tuKhoa));
        if(filter.isEmpty())
            Lib.printError("Khong tim thay");
        else
        {
            xuatTieuDe();
            for(PhieuNhap phieuNhap : filter)
                phieuNhap.inPhieu();
        }
    }

    public String nhapNCC(DanhSachNhaCungCap danhSachNhaCungCap){
        String idNCC;
        while(true)
        {
            danhSachNhaCungCap.xuatDS();
            idNCC = Lib.takeStringInput("Nhap ma nha cung cap: ");
            if(danhSachNhaCungCap.timKiemTheoID(idNCC) != null)
                return idNCC;
            else
                Lib.printError("Khong co nha cung cap nay");
        }
    }

    public void add(Nguoi nguoi, DanhSachDT danhSachDT, DanhSachNhaCungCap danhSachNhaCungCap){
        String idPhieu = getID();
        String idncc = nhapNCC(danhSachNhaCungCap);

        DSChiTietPhieu dsChiTietPhieu = new DSChiTietPhieu();
        boolean finish = false;
        do {
            danhSachDT.xuatDS();
            System.out.println("1. Nhap dien thoai");
            System.out.println("2. Xac nhan nhap hang");
            switch (Lib.takeInputChoice(1, 2))
            {
                case 1 -> {
                    String iddt = Lib.takeStringInput("Nhap ma dien thoai: ");
                    int index = danhSachDT.timkiemmaDienThoai(iddt);
                    if(index != -1)
                    {
                        int sl = Lib.takeIntegerInput("Nhap so luong: ");
                        ChiTietPhieu chiTietPhieu = dsChiTietPhieu.search(iddt);
                        if(chiTietPhieu != null)
                            chiTietPhieu.setSoLuong(chiTietPhieu.getSoLuong() + sl);
                        else
                            dsChiTietPhieu.add(new ChiTietPhieu(iddt, sl, danhSachDT.getListDT()[index].getgiathanh()));
                    }
                    else
                        Lib.printError("Khong co dien thoai nay");
                }
                case 2 -> finish = true;
            }
            if(!finish)
                Lib.clearScreen();
        }while (!finish);

        dsPhieuNhap.add(new PhieuNhap(idPhieu, Lib.getDateNow(), idncc, nguoi.getId(), dsChiTietPhieu, dsChiTietPhieu.tinhTongTien()));

        for (int i = 0; i < dsChiTietPhieu.getSize(); i++)
        {
            ChiTietPhieu chiTietPhieu = dsChiTietPhieu.getChiTietPhieus()[i];
            DienThoai dienThoai = danhSachDT.getListDT()[danhSachDT.timkiemmaDienThoai(chiTietPhieu.getIDDienThoai())];
            dienThoai.setSoLuong(dienThoai.getSoLuong() + chiTietPhieu.getSoLuong());
        }
    }

    public void menu(DanhSachDT danhSachDT, Nguoi nguoi, Shop shop, DanhSachNhaCungCap danhSachNhaCungCap)
    {
        boolean thoatXemDSPhieu = false;
        while(true)
        {
            xuatTieuDe();
            xuatDS();
            System.out.println("1. Xem chi tiet phieu nhap");
            System.out.println("2. Them phieu nhap");
            System.out.println("3. Xoa phieu nhap");
            System.out.println("4. Tim kiem trong bang");
            System.out.println("0. Quay lai");
            switch (Lib.takeInputChoice(0,4))
            {
                case 1 -> xemChiTietPhieu();
                case 2 -> add(nguoi, danhSachDT, danhSachNhaCungCap);
                case 3 -> xoaPhieu();
                case 4 -> timKiemTrongBang();
                case 0 -> thoatXemDSPhieu = true;
            }
            if (thoatXemDSPhieu)
                break;
            Lib.clearScreen();
        }
    }



}
