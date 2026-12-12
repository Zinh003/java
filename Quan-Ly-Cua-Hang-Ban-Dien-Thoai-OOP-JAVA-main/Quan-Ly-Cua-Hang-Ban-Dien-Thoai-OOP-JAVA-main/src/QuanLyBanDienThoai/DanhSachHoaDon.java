/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
*/
package QuanLyBanDienThoai;
//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;

/**
 *
 * @author User
 */
public class DanhSachHoaDon implements Serializable, DanhSach {
    private ArrayList<HoaDon> hoaDonArrayList = new ArrayList<>();
    private int count = 0;

    public DanhSachHoaDon(DanhSachDT danhSachDT)
    {
        DanhSachChiTietHoaDon a = new DanhSachChiTietHoaDon();
        DienThoai dt1 = danhSachDT.getListDT()[0];
        DienThoai dt2 = danhSachDT.getListDT()[1];
        DienThoai dt3 = danhSachDT.getListDT()[2];
        DienThoai dt4 = danhSachDT.getListDT()[3];
        a.getCthd().add(new ChiTietHoaDon(dt1.getmaDienThoai(), 10, dt1.getgiathanh()));
        a.getCthd().add(new ChiTietHoaDon(dt2.getmaDienThoai(), 3, dt2.getgiathanh()));
        a.getCthd().add(new ChiTietHoaDon(dt3.getmaDienThoai(), 6, dt3.getgiathanh()));
        dt1.mua(10);
        dt2.mua(3);
        dt3.mua(6);
        hoaDonArrayList.add(new HoaDon(getID(), "nam", "minh", "12/12/2020", a.tinhTongTien(),  a, "Da xac nhan"));

        DanhSachChiTietHoaDon b = new DanhSachChiTietHoaDon();
        b.getCthd().add(new ChiTietHoaDon(dt2.getmaDienThoai(), 6, dt2.getgiathanh()));
        b.getCthd().add(new ChiTietHoaDon(dt3.getmaDienThoai(), 4, dt3.getgiathanh()));
        dt2.mua(6);
        dt3.mua(4);
        hoaDonArrayList.add(new HoaDon(getID(), "nam", "minh", "1/2/2021", b.tinhTongTien(),  b, "Da xac nhan"));

        DanhSachChiTietHoaDon c = new DanhSachChiTietHoaDon();
        c.getCthd().add(new ChiTietHoaDon(dt1.getmaDienThoai(), 22, dt1.getgiathanh()));
        c.getCthd().add(new ChiTietHoaDon(dt3.getmaDienThoai(), 40, dt3.getgiathanh()));
        dt1.mua(22);
        dt3.mua(40);
        hoaDonArrayList.add(new HoaDon(getID(), "nam", "sinh", "11/2/2021", c.tinhTongTien(),  c, "Da xac nhan"));

        DanhSachChiTietHoaDon d = new DanhSachChiTietHoaDon();
        d.getCthd().add(new ChiTietHoaDon(dt1.getmaDienThoai(), 55, dt1.getgiathanh()));
        d.getCthd().add(new ChiTietHoaDon(dt3.getmaDienThoai(), 11, dt3.getgiathanh()));
        dt1.mua(55);
        dt3.mua(11);
        hoaDonArrayList.add(new HoaDon(getID(), "nam", "sinh", "26/5/2021", d.tinhTongTien(),  d, "Da xac nhan"));

        DanhSachChiTietHoaDon e = new DanhSachChiTietHoaDon();
        e.getCthd().add(new ChiTietHoaDon(dt1.getmaDienThoai(), 33, dt1.getgiathanh()));
        e.getCthd().add(new ChiTietHoaDon(dt2.getmaDienThoai(), 61, dt2.getgiathanh()));
        dt1.mua(33);
        dt2.mua(61);
        hoaDonArrayList.add(new HoaDon(getID(), "nam", "minh", "30/7/2021", e.tinhTongTien(),  e, "Da xac nhan"));

        DanhSachChiTietHoaDon f = new DanhSachChiTietHoaDon();
        f.getCthd().add(new ChiTietHoaDon(dt1.getmaDienThoai(), 11, dt3.getgiathanh()));
        f.getCthd().add(new ChiTietHoaDon(dt2.getmaDienThoai(), 22, dt4.getgiathanh()));
        dt3.mua(11);
        dt4.mua(22);
        hoaDonArrayList.add(new HoaDon(getID(), "nam", "minh", "29/8/2021", f.tinhTongTien(),  f, "Da xac nhan"));

        DanhSachChiTietHoaDon g = new DanhSachChiTietHoaDon();
        g.getCthd().add(new ChiTietHoaDon(dt1.getmaDienThoai(), 5, dt2.getgiathanh()));
        g.getCthd().add(new ChiTietHoaDon(dt2.getmaDienThoai(), 7, dt4.getgiathanh()));
        dt2.mua(5);
        dt4.mua(7);
        hoaDonArrayList.add(new HoaDon(getID(), "", "minh", "28/12/2021", g.tinhTongTien(),  g, "Dang cho xac nhan"));
    }

    private HoaDon timKiemHoaDonTheoID(String id, Nguoi nguoi)
    {
        if(nguoi instanceof NhanVienBanHang)
            return hoaDonArrayList.stream().filter(x -> x.getMahd().equals(id)).findAny().orElse(null);
        else
            return hoaDonArrayList.stream().filter(x -> x.getMahd().equals(id) && x.getMakh().equals(nguoi.getId())).findAny().orElse(null);
    }

    public String getID()
    {
        count++;
        Integer a = count;
        String str = a.toString();
        while(str.length() != 3)
            str = "0" + str;
        str = "HD" + str;
        return str;
    }

    public void themHDCuaKhachHang(DanhSachDT danhSachDT, Nguoi nguoi, Shop shop){
        System.out.println(Lib.toBlueText("Mua dien thoai"));
        String mahd = getID();
        String manv = "";
        String makh = nguoi.getId();

        DanhSachChiTietHoaDon ds = new DanhSachChiTietHoaDon();
        ds.NhapCTHD(danhSachDT);

        String timexuat = Lib.getDateNow();
        hoaDonArrayList.add(new HoaDon(mahd, manv,makh,timexuat, ds.tinhTongTien(), ds, "Dang cho xac nhan"));
    }

    public void suaHD(DanhSachDT danhSachDT, Nguoi nguoi, Shop shop)
    {
        String id = Lib.takeStringInput("Ma hoa don can sua: ");
        HoaDon hoaDon = timKiemHoaDonTheoID(id, nguoi);
        if(hoaDon == null)
        {
            Lib.printError("Khong co hoa don do");
            return;
        }
        boolean out = false;
        do {
            xuatChiTietHoaDon(hoaDon);
            System.out.println("-------Sua thong tin hoa don---------");
            System.out.println("1. Sua so luong trong chi tiet hoa don");
            System.out.println("2. Xoa dien thoai trong chi tiet hoa don");
            System.out.println("0. Thoat");
            switch (Lib.takeInputChoice(0, 2))
            {
                case 1 -> {
                    String iddt = Lib.takeStringInput("Nhap ma dien thoai can sua: ");
                    ChiTietHoaDon chiTietHoaDon = hoaDon.getDsCTHD().timKiemTheoIDHoaDon(iddt);
                    if(chiTietHoaDon == null)
                        Lib.printError("Khong co ma dien thoai nay trong chi tiet hoa don");
                    else
                    {
                        int num = Lib.takeIntegerInput("Nhap so luong moi: ");
                        chiTietHoaDon.setSluong(num);
                        hoaDon.setTongtien(hoaDon.getDsCTHD().tinhTongTien());
                    }
                }
                case 2 -> {
                    String iddt = Lib.takeStringInput("Nhap ma dien thoai can xoa: ");
                    ChiTietHoaDon chiTietHoaDon = hoaDon.getDsCTHD().timKiemTheoIDHoaDon(iddt);
                    if(chiTietHoaDon == null)
                        Lib.printError("Khong co ma dien thoai nay trong chi tiet hoa đon");
                    else
                        hoaDon.getDsCTHD().delete(chiTietHoaDon);
                }
                case 0 -> out = true;
            }
            if(!out)
                Lib.clearScreen();
        }while(!out);
    }

    public void timHD(Nguoi nguoi)
    {
        System.out.println("------Tim hoa don------");
        String tuKhoa = Lib.takeStringInput("Nhap tu khoa can tim: ");
        ArrayList<HoaDon> filter = new ArrayList<>();
        for (HoaDon hoaDon: hoaDonArrayList)
        {
            int gia;
            try {gia = Integer.parseInt(tuKhoa);}
            catch (NumberFormatException ignored) {gia = Integer.MIN_VALUE;}
            if(hoaDon.getMakh().equals(nguoi.getId()) || nguoi instanceof NhanVienBanHang)
            {
                if(
                        hoaDon.getMahd().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                                hoaDon.getMakh().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                                hoaDon.getTinhTrang().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                                hoaDon.getTongtien() == gia ||
                                hoaDon.getTimexuat().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT))
                )
                {
                    filter.add(hoaDon);
                }
            }

        }

        System.out.println(Lib.toBlueText("Ket qua tim kiem theo tu khoa: ")  + Lib.toGreenText(tuKhoa));
        if(filter.isEmpty())
            Lib.printError("Khong co hoa don nao");
        else
        {
            xuatTieuDe();
            for (HoaDon hoaDon : filter)
                    hoaDon.xuatThongTin();
        }

    }


    public void xoaHD(Nguoi nguoi){
        System.out.println(Lib.toBlueText("---------Xoa hoa don--------"));
        String idHoaDon = Lib.takeStringInput("-Ma hoa don can xoa: ");
        HoaDon hoaDon = timKiemHoaDonTheoID(idHoaDon, nguoi);
       
        if(hoaDon != null){
            hoaDonArrayList.remove(hoaDon);
            Lib.printMessage("Hoa don da xoa khoi danh sach");
        }else{
            Lib.printError("Hoa don khong co trong danh sach");
        }
   }
    //┘ └ ┌ ┐ ├ ┤ ┴ ┬ ┼ │ ─

    public void xuatTieuDe()
    {
       System.out.printf("┌%-20s┬%-20s┬%-20s┬%-10s┬%-15s┬%-25s┐ \n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 10), Lib.repeatStr("─", 15), Lib.repeatStr("─", 25));
       System.out.printf("|%-20s│%-20s│%-20s│%-10s│%-15s│%-25s| \n", "Ma hoa đon" , "Ma nhan vien","Ma khach hang","Thoi gian","Tong tien", "Tinh trang");
       System.out.printf("├%-20s┼%-20s┼%-20s┼%-10s┼%-15s┼%-25s┤ \n", Lib.repeatStr("─", 20) , Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 10), Lib.repeatStr("─", 15), Lib.repeatStr("─", 25));
    }

    private void xuatChiTietHoaDon(HoaDon hoaDon)
    {
       xuatTieuDe();
       hoaDon.xuatThongTin();
       System.out.printf("├%-20s┴%-20s┴%-20s┴%-10s┴%-15s┴%-25s┤ \n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 10), Lib.repeatStr("─", 15), Lib.repeatStr("─", 25));
       hoaDon.getDsCTHD().XuatCTHD();
       System.out.printf("└%-20s┴%-20s┴%-20s┴%-10s─%-15s┴%-25s┘ \n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 10), Lib.repeatStr("─", 15), Lib.repeatStr("─", 25));
   }

   public void xuatDS() {}

    public void xuatHD(Nguoi nguoi){
        int count = 0;
        System.out.println(Lib.toBlueText("-----Danh sach hoa đon-------"));
        xuatTieuDe();
        for (HoaDon hoaDon : hoaDonArrayList)
        {
            if(hoaDon.getMakh().equals(nguoi.getId()) || nguoi instanceof NhanVienBanHang)
            {
                hoaDon.xuatThongTin();
                count++;
            }
        }

        if(count == 0)
            Lib.printError("Khong co hoa đon nao");
    }


    private void xemChiTietHoaDon(Nguoi nguoi)
    {
        String id = Lib.takeStringInput("Nhap ma hoa đon can xem: ");
        HoaDon hoaDon = timKiemHoaDonTheoID(id, nguoi);
        if (hoaDon == null)
            Lib.printError("Khong co hoa đon nay");
        else
            xuatChiTietHoaDon(hoaDon);
    }

    private void xacNhanHoaDon(Nguoi nguoi, DSPhieuXuat dsPhieuXuat)
    {
        String id = Lib.takeStringInput("Nhap ma hoa đon can xac nhan: ");
        HoaDon hoaDon = hoaDonArrayList.stream().filter(x -> x.getMahd().equals(id)).findAny().orElse(null);
        if (hoaDon == null)
            Lib.printError("Khong tim thay");
        else {
            if(hoaDon.getTinhTrang().equals("Dang cho xac nhan"))
            {
                hoaDon.setManv(nguoi.getId());
                hoaDon.setTinhTrang("Da xac nhan");
                dsPhieuXuat.add(hoaDon);
            }
            else
                Lib.printError("Khong thuc hien duoc");
        }
    }

    private void xacNhanDaNhanDuocHang(Nguoi nguoi)
    {
        String id = Lib.takeStringInput("Nhap ma hoa đon can xac nhan: ");
        HoaDon hoaDon = timKiemHoaDonTheoID(id, nguoi);
        if(hoaDon != null)
        {
            if(hoaDon.getTinhTrang().equals("Đa xuat kho"))
                hoaDon.setTinhTrang("Đa nhan hang");
        }
        else
            Lib.printError("Khong thuc hien duoc");
    }

    private void thongKeCacHoaTheoKhachHang()
    {
        String makh = Lib.takeStringInput("Nhap ma khach hang: ");
        int tongDoanhThu = 0;
        xuatTieuDe();
        for(HoaDon hoaDon : hoaDonArrayList)
        {
            if(hoaDon.getMakh().contains(makh) && hoaDon.getTinhTrang().equals("Da nhan hang"))
            {
                hoaDon.xuatThongTin();
                tongDoanhThu += hoaDon.getTongtien();
            }
        }
        System.out.println("Tong doanh thu: " + Lib.toGreenText(String.valueOf(tongDoanhThu)));
    }

    private void thongKeCacHoaTheoNhanVien()
    {
        String manv = Lib.takeStringInput("Nhap ma nhan vien: ");
        int tongDoanhThu = 0;
        xuatTieuDe();
        for(HoaDon hoaDon : hoaDonArrayList)
        {
            if(hoaDon.getManv().contains(manv) && hoaDon.getTinhTrang().equals("Da nhan hang"))
            {
                hoaDon.xuatThongTin();
                tongDoanhThu += hoaDon.getTongtien();
            }
        }
        System.out.println("Tong doanh thu: " + Lib.toGreenText(String.valueOf(tongDoanhThu)));
    }

    private void thongKeTheoKhoangThoiGian()
    {
        String from = Lib.takeDateInput("Tu ngay: ");
        String to = Lib.takeDateInput("Den ngay: ");
        int tongDoanhThu = 0;
        xuatTieuDe();
        for(HoaDon hoaDon : hoaDonArrayList)
        {
            if(hoaDon.getTinhTrang().equals("Da nhan hang") && Lib.kiemTraKhoangThoiGian(from, hoaDon.getTimexuat(), to))
            {
                hoaDon.xuatThongTin();
                tongDoanhThu += hoaDon.getTongtien();
            }
        }
        System.out.println("Tong doanh thu: " + Lib.toGreenText(String.valueOf(tongDoanhThu)));
    }

    private void thongKeTheoKhoangTongTienHoaDon()
    {
        int from = Lib.takeIntegerInput("Hoa don tong tien tu: ");
        int to = Lib.takeIntegerInput("Hoa đon tong tien den: ");
        int tongDoanhThu = 0;
        xuatTieuDe();
        for(HoaDon hoaDon : hoaDonArrayList)
        {
            if(hoaDon.getTinhTrang().equals("Da nhan hang") && hoaDon.getTongtien() >= from && hoaDon.getTongtien() <= to)
            {
                hoaDon.xuatThongTin();
                tongDoanhThu += hoaDon.getTongtien();
            }
        }
        System.out.println("Tong doanh thu: " + Lib.toGreenText(String.valueOf(tongDoanhThu)));
    }

    public void menuThongKeHoaDon(DanhSachDT danhSachDT, Nguoi nguoi, Shop shop)
    {
        boolean out = false;
        int tongDoanhThu = 0;
        do {
            xuatTieuDe();
            for(HoaDon hoaDon : hoaDonArrayList)
            {
                if(hoaDon.getTinhTrang().equals("Da nhan hang"))
                {
                    hoaDon.xuatThongTin();
                    tongDoanhThu += hoaDon.getTongtien();
                }
            }

            System.out.println("Tong doanh thu: " + Lib.toGreenText(String.valueOf(tongDoanhThu)));
            System.out.println(Lib.toBlueText("-----THONG KE HOA DON------"));
            System.out.println("1. Thong ke theo khach hang");
            System.out.println("2. Thong ke theo nhan vien");
            System.out.println("3. Thong ke theo khoang thoi gian");
            System.out.println("4. Thong ke theo khoang tong tien của hoa don");
            System.out.println("0. Thoát");
            switch (Lib.takeInputChoice(0, 4))
            {
                case 1 -> {thongKeCacHoaTheoKhachHang();}
                case 2 -> {thongKeCacHoaTheoNhanVien();}
                case 3 -> {thongKeTheoKhoangThoiGian();}
                case 4 -> {thongKeTheoKhoangTongTienHoaDon();}
                case 0 -> out = true;
            }
            if(!out)
                Lib.clearScreen();
        }while (!out);
    }

    public void thongKeTheoHangDienThoai(DanhSachDT danhSachDT, DanhSachNSX danhSachNSX)
    {

        System.out.println("Chọn hang can thong ke");
        System.out.println("1. Apple");
        System.out.println("2. SamSung");
        System.out.println("3. Oppo");
        System.out.println("4. Nokia");
        String tenNSX = "";
        switch (Lib.takeInputChoice(1, 4))
        {
            case 1 -> tenNSX = "Apple";
            case 2 -> tenNSX = "SamSung";
            case 3 -> tenNSX = "Oppo";
            case 4 -> tenNSX = "Nokia";
        }

        NhaSX nhaSX = new NhaSX();
        for (NhaSX obj : danhSachNSX.getNsxArray())
        {
            if(obj.gettenNSX().equals(tenNSX));
            {
                nhaSX = obj;
                break;
            }
        }

        System.out.println(Lib.toBlueText("---------DANH SACH MAT HANG DA BAN--------"));
        System.out.println("Thong ke theo " + Lib.toGreenText(tenNSX));
        System.out.printf("┌%-20s┬%-20s┬%-20s┬%-20s┐\n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20));
        System.out.printf("│%-20s│%-20s│%-20s│%-20s│\n", "Ma dien thoai", "Ten dien thoại", "So luong da ban", "Tong tien");
        System.out.printf("├%-20s┼%-20s┼%-20s┼%-20s┤\n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20));

        int tongDoanhThu = 0;
        int []soLuong = new int[danhSachDT.getsoLuong()];
        int []tongTien = new int[danhSachDT.getsoLuong()];

        for(HoaDon hoaDon : hoaDonArrayList)
        {
            if(hoaDon.getTinhTrang().equals("Da nhan hang"))
            {
                for(ChiTietHoaDon chiTietHoaDon : hoaDon.getDsCTHD().getCthd())
                {
                    int index = danhSachDT.timkiemmaDienThoai(chiTietHoaDon.getMadienthoai());
                    if(danhSachDT.getListDT()[index].getmaNSX().equals(nhaSX.getmaNSX()))
                    {
                        if(index != -1)
                        {
                            soLuong[index] += chiTietHoaDon.getSluong();
                            tongTien[index] += chiTietHoaDon.getSluong() * chiTietHoaDon.getGia();
                            tongDoanhThu += chiTietHoaDon.getSluong() * chiTietHoaDon.getGia();
                        }
                    }
                }
            }
        }

        for (int i = 0; i < danhSachDT.getsoLuong(); i++) {
            DienThoai dienThoai = danhSachDT.getListDT()[i];
            if(dienThoai.getmaNSX().equals(nhaSX.getmaNSX()))
                System.out.printf("│%-20s│%-20s│%-20s│%-20s│\n", dienThoai.getmaDienThoai(), dienThoai.gettenDienThoai(), soLuong[i], tongTien[i]);
        }

        System.out.println("Tổng doanh thu: " + Lib.toGreenText(String.valueOf(tongDoanhThu)));


    }

    public void menuThongKeMatHang(DanhSachDT danhSachDT, DanhSachNSX danhSachNSX)
    {
        boolean out = false;
        int tongDoanhThu = 0;
        do {
            System.out.println(Lib.toBlueText("--------DANH SÁCH MẶT HÀNG ĐÃ BÁN--------"));
            System.out.printf("┌%-20s┬%-20s┬%-20s┬%-20s┐\n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20));
            System.out.printf("│%-20s│%-20s│%-20s│%-20s│\n", "Mã điện thoại", "Tên điện thoại", "Số lượng đã bán", "Tổng tiền");
            System.out.printf("├%-20s┼%-20s┼%-20s┼%-20s┤\n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20));

            int []soLuong = new int[danhSachDT.getsoLuong()];
            int []tongTien = new int[danhSachDT.getsoLuong()];

            for(HoaDon hoaDon : hoaDonArrayList)
            {
                if(hoaDon.getTinhTrang().equals("Da nhan hang"))
                {
                    for(ChiTietHoaDon chiTietHoaDon : hoaDon.getDsCTHD().getCthd())
                    {
                        int index = danhSachDT.timkiemmaDienThoai(chiTietHoaDon.getMadienthoai());
                        if(index != -1)
                        {
                            soLuong[index] += chiTietHoaDon.getSluong();
                            tongTien[index] += chiTietHoaDon.getSluong() * chiTietHoaDon.getGia();
                            tongDoanhThu += chiTietHoaDon.getSluong() * chiTietHoaDon.getGia();
                        }
                    }
                }
            }

            for (int i = 0; i < danhSachDT.getsoLuong(); i++) {
                DienThoai dienThoai = danhSachDT.getListDT()[i];
                System.out.printf("│%-20s│%-20s│%-20s│%-20s│\n", dienThoai.getmaDienThoai(), dienThoai.gettenDienThoai(), soLuong[i], tongTien[i]);
            }

            System.out.println("Tong doanh thu: " + Lib.toGreenText(String.valueOf(tongDoanhThu)));
            System.out.println("-------THONG KE MAT HANG-------");
            System.out.println("1. Thong ke theo hang dien thoai");
            System.out.println("0. Thoat");
            switch (Lib.takeInputChoice(0, 1))
            {
                case 1 -> thongKeTheoHangDienThoai(danhSachDT, danhSachNSX);
                case 0 -> out = true;
            }
            if(!out)
                Lib.clearScreen();
        }while (!out);
    }

    public void menuHD(DanhSachDT danhSachDT, Nguoi nguoi, Shop shop, DSPhieuXuat dsPhieuXuat){
        boolean out = false;
        //Menu của nhân viên bán hàng
        if(nguoi instanceof NhanVienBanHang)
        {
            do{
                xuatHD(nguoi);
                System.out.println(Lib.toBlueText("------MENU HOA DON------"));
                System.out.println("1. Xem chi tiet hoa don");
                System.out.println("2. Sua thông tin hoa don");
                System.out.println("3. Tim kiem trong bang");
                System.out.println("4. Xoa hoa don");
                System.out.println("5. Xac nhan hoa don");
                System.out.println("0. Thoat menu");
                switch (Lib.takeInputChoice(0, 5)) {
                    case 1 -> xemChiTietHoaDon(nguoi);
                    case 2 -> suaHD(danhSachDT, nguoi, shop);
                    case 3 -> timHD(nguoi);
                    case 4 -> xoaHD(nguoi);
                    case 5 -> xacNhanHoaDon(nguoi, dsPhieuXuat);
                    case 0 -> out = true;
                }
                if(!out)
                    Lib.clearScreen();
            }while(!out);
        }
        else //Menu của khách hàng
        {
            do{
                xuatHD(nguoi);
                System.out.println(Lib.toBlueText("----------MENU HOA DON--------"));
                System.out.println("1. Xem chi tiet hoa don");
                System.out.println("2. Mua dien thoai");
                System.out.println("3. Tim kiem trong bang");
                System.out.println("4. Xac nhan hoa đon da nhan đuoc hang");
                System.out.println("0. Thoát menu");
                switch (Lib.takeInputChoice(0, 4)) {
                    case 1 -> xemChiTietHoaDon(nguoi);
                    case 2 -> themHDCuaKhachHang(danhSachDT, nguoi, shop);
                    case 3 -> timHD(nguoi);
                    case 4 -> xacNhanDaNhanDuocHang(nguoi);
                    case 0 -> out = true;
                }
                if(!out)
                    Lib.clearScreen();
            }while(!out);
        }

    }

    public ArrayList<HoaDon> getHoaDonArrayList() {
        return hoaDonArrayList;
    }

    public void setHoaDonArrayList(ArrayList<HoaDon> hoaDonArrayList) {
        this.hoaDonArrayList = hoaDonArrayList;
    }
}