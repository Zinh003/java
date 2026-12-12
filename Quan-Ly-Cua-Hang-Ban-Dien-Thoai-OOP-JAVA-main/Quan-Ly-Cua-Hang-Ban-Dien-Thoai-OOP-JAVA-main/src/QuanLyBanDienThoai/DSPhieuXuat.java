									 package QuanLyBanDienThoai;

import java.io.Serializable;
import java.util.ArrayList;
//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 
public class DSPhieuXuat implements Serializable, DanhSach{
    private ArrayList<PhieuXuat> dsPhieuXuat;
    private int count = 0;

    public DSPhieuXuat(Nguoi nguoi, DanhSachHoaDon danhSachHoaDon)
    {
        dsPhieuXuat = new ArrayList<>();
        int count = 0;
        for (HoaDon hoaDon : danhSachHoaDon.getHoaDonArrayList())
        {
            if(hoaDon.getTinhTrang().equals("Da xac nhan"))
            {
                DSChiTietPhieu dsctp = new DSChiTietPhieu();
                DanhSachChiTietHoaDon dscthd = hoaDon.getDsCTHD();
                for (ChiTietHoaDon cthd : dscthd.getCthd())
                {
                    ChiTietPhieu obj = new ChiTietPhieu(cthd.getMadienthoai(), cthd.getSluong(), cthd.getGia());
                    dsctp.add(obj);
                }
                if(count <= 4)
                {
                    PhieuXuat phieuXuat = new PhieuXuat(getID(), hoaDon.getTimexuat(), hoaDon.getManv(),
                            nguoi.getId(), dsctp, dsctp.tinhTongTien(), hoaDon.getMahd());
                    dsPhieuXuat.add(phieuXuat);
                    phieuXuat.xuatHang(nguoi, danhSachHoaDon);
                }
                else if(count == 5)
                {
                    PhieuXuat phieuXuat = new PhieuXuat(getID(), hoaDon.getTimexuat(), hoaDon.getManv(),
                            nguoi.getId(), dsctp, dsctp.tinhTongTien(), hoaDon.getMahd());
                    dsPhieuXuat.add(phieuXuat);
                }
                count++;
            }
        }

        count = 0;
        for (HoaDon hoaDon : danhSachHoaDon.getHoaDonArrayList())
        {
            if(count <= 3)
            {
                if(hoaDon.getTinhTrang().equals("Da xuat kho"))
                {
                    hoaDon.setTinhTrang("Da nhan hang");
                }
            }
            count++;
        }


   }

    public String getID() {
        count++;
        int a = count;
        String str = Integer.toString(a);
        while(str.length() != 3)
            str = "0" + str;
        str = "PX" + str;
        return str;
    }

    //┘ └ ┌ ┐ ├ ┤ ┴ ┬ ┼ │ ─
    public void xuatTieuDe() {
        System.out.println(Lib.toBlueText("-------Danh sach phieu xuat----------"));
        System.out.printf("┌%-8s┬%-8s┬%-12s┬%-16s┬%-25s┬%-25s┬%-16s┐\n", Lib.repeatStr("─", 8),
                Lib.repeatStr("─", 8), Lib.repeatStr("─", 12),
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 25),
                Lib.repeatStr("─", 25), Lib.repeatStr("─", 16));
        System.out.printf("│%-8s│%-8s│%-12s│%-16s│%-25s│%-25s│%-16s│\n", "ID phieu", "Hoa don", "Date", "Tong tien",
                "ID nhan vien ban hang", "ID nhan vien thu kho", "Tinh trang");
        System.out.printf("├%-8s┼%-8s┼%-12s┼%-16s┼%-25s┼%-25s┼%-16s┤\n", Lib.repeatStr("─", 8),
                Lib.repeatStr("─", 8), Lib.repeatStr("─", 12),
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 25),
                Lib.repeatStr("─", 25), Lib.repeatStr("─", 16));
    }

    public void xuatDS() {
        if (!dsPhieuXuat.isEmpty()) {
            for (PhieuXuat phieuXuat : dsPhieuXuat) {
                phieuXuat.inPhieu();
            }
        } else {
            Lib.printError("Danh sach phieu dang rong");
        }
    }

    public Phieu timKiemTheoIDPhieu(String id) {
        return dsPhieuXuat.stream().filter(x -> x.getIDPhieu().equals(id)).findFirst().orElse(null);
    }

    public void xoaPhieu() {
        if (dsPhieuXuat.isEmpty()) {
            Lib.printError("Danh sach phieu dang rong");
            return;
        }
        String idPhieu = Lib.takeStringInput("Nhap vao id phieu can xoa: ");
        PhieuXuat phieu = dsPhieuXuat.stream()
                .filter(x -> x.IDPhieu.equals(idPhieu))
                .findAny()
                .orElse(null);
        if (phieu == null)
            Lib.printError("Khong co ma phieu do trong danh sach");
        else {
            dsPhieuXuat.remove(phieu);
            Lib.printMessage("Xoa phieu thanh cong");
        }
    }

    private void timKiemTrongBang(){
        String tuKhoa = Lib.takeStringInput("Nhap tu khoa can tim: ");
        ArrayList<PhieuXuat> filter = new ArrayList<>();
        int tongTien = 0;

        for (PhieuXuat phieuXuat : dsPhieuXuat)
        {
            try{tongTien = Integer.parseInt(tuKhoa);}
            catch (NumberFormatException ignored){}

            boolean check = Lib.subStrInStrIgnoreCase(phieuXuat.getDate(), tuKhoa) ||
                    Lib.subStrInStrIgnoreCase(phieuXuat.getIDNhanVien(), tuKhoa) ||
                    Lib.subStrInStrIgnoreCase(phieuXuat.getIDNhanVienThuKho(), tuKhoa) ||
                    Lib.subStrInStrIgnoreCase(phieuXuat.getTinhTrang(), tuKhoa) ||
                    phieuXuat.getSumMoney() == tongTien;
            if(check)
                filter.add(phieuXuat);
        }

        System.out.println(Lib.toBlueText("Ket qua tim kiem theo tu khoa: ")  + Lib.toGreenText(tuKhoa));
        if(filter.isEmpty())
            Lib.printError("Khong tim thay");
        else
        {
            xuatTieuDe();
            for(PhieuXuat phieuXuat : filter)
                phieuXuat.inPhieu();
        }
    }

    public void add(HoaDon hoaDon){
        DSChiTietPhieu dsctp = new DSChiTietPhieu();
        DanhSachChiTietHoaDon dscthd = hoaDon.getDsCTHD();
        for (ChiTietHoaDon cthd : dscthd.getCthd())
        {
            ChiTietPhieu obj = new ChiTietPhieu(cthd.getMadienthoai(), cthd.getSluong(), cthd.getGia());
            dsctp.add(obj);
        }
        dsPhieuXuat.add(new PhieuXuat(getID(), hoaDon.getTimexuat(), hoaDon.getManv(),
                "", dsctp, dsctp.tinhTongTien(), hoaDon.getMahd()));
    }

    public void xemChiTietPhieu(Nguoi nguoi, DanhSachHoaDon danhSachHoaDon){
        if(dsPhieuXuat.isEmpty())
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
            boolean out = false;
            do
            {
                obj.xemChiTietPhieu();
                System.out.println("1. Xac nhan xuat kho");
                System.out.println("0. Thoat");
                switch (Lib.takeInputChoice(0, 1))
                {
                    case 1 -> ((PhieuXuat) obj).xuatHang(nguoi, danhSachHoaDon);
                    case 0 -> out = true;
                }
                if(!out)
                    Lib.clearScreen();
            }while(!out);

        }
    }

    public void menu(Nguoi nguoi, DanhSachHoaDon danhSachHoaDon)
    {
        boolean thoatXemDSPhieu = false;
        while(true)
        {
            xuatTieuDe();
            xuatDS();
            System.out.println(Lib.toBlueText("----------Menu phieu xuat-------"));
            System.out.println("1. Xem chi tiet phieu xuat");
            System.out.println("2. Xoa phieu xuat");
            System.out.println("3. Tim kiem trong bang");
            System.out.println("0. Quay lai");
            switch (Lib.takeInputChoice(0,3))
            {
                case 1 -> xemChiTietPhieu(nguoi, danhSachHoaDon);
                case 2 -> xoaPhieu();
                case 3 -> timKiemTrongBang();
                case 0 -> thoatXemDSPhieu = true;
            }
            if (thoatXemDSPhieu)
                break;
            Lib.clearScreen();
        }

    }

}
