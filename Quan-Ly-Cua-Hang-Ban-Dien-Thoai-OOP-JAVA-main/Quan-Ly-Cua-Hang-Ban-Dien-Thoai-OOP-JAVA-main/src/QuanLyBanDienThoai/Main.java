 package QuanLyBanDienThoai;
//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 
public class Main {

    public static void main(String[] args) {
        boolean exit = false;

        //Load nguoi----------
        Shop shop = null;
        shop = (Shop) Lib.load(shop, "dbNguoi");
        if(shop == null)
        {
            shop = new Shop();
            Lib.save(shop, "dbNguoi");
        }

        //Load nha cung cap----
        DanhSachNhaCungCap dsncc = null;
        dsncc = (DanhSachNhaCungCap) Lib.load(dsncc, "dbNhaCungCap");
        if(dsncc == null)
        {
            dsncc = new DanhSachNhaCungCap();
            Lib.save(dsncc, "dbNhaCungCap");
        }

        //Load nsx-------------
        DanhSachNSX danhSachNSX = null;
        danhSachNSX = (DanhSachNSX) Lib.load(danhSachNSX, "dbNSX");
        if(danhSachNSX == null)
        {
            danhSachNSX = new DanhSachNSX();
            Lib.save(danhSachNSX, "dbNSX");
        }


        //Load dt-------------
        DanhSachDT danhSachDT = null;
        danhSachDT = (DanhSachDT) Lib.load(danhSachDT, "dbDienThoai");
        if(danhSachDT == null)
        {
            danhSachDT = new DanhSachDT();
            Lib.save(danhSachDT, "dbDienThoai");
        }

        //Load hoa don------
        DanhSachHoaDon danhSachHoaDon = null;
        danhSachHoaDon = (DanhSachHoaDon) Lib.load(danhSachHoaDon, "dbHoaDon");
        if(danhSachHoaDon == null)
        {
            danhSachHoaDon = new DanhSachHoaDon(danhSachDT);
            Lib.save(danhSachHoaDon, "dbHoaDon");
        }

        //Load phieu nhap----------
        DSPhieuNhap dsPhieuNhap = null;
        dsPhieuNhap = (DSPhieuNhap) Lib.load(dsPhieuNhap, "dbPhieuNhap");
        if(dsPhieuNhap == null)
        {
            dsPhieuNhap = new DSPhieuNhap(danhSachDT);
            Lib.save(dsPhieuNhap, "dbPhieuNhap");
        }

        //Load phieu xuat----------
        DSPhieuXuat dsPhieuXuat = null;
        dsPhieuXuat = (DSPhieuXuat) Lib.load(dsPhieuXuat, "dbPhieuXuat");
        if(dsPhieuXuat == null)
        {
            dsPhieuXuat = new DSPhieuXuat(shop.timKiemTheoID("vu"), danhSachHoaDon);
            Lib.save(dsPhieuXuat, "dbPhieuXuat");
            Lib.save(danhSachHoaDon, "dbHoaDon");
        }

        System.out.printf("+%-30s%-5s%-25s+\n", Lib.repeatStr("-", 30), "Cua hang ban dien thoai", Lib.repeatStr("-", 25));
        while(true)
        {
            System.out.printf("+%-30s%-5s%-25s+\n", Lib.repeatStr("-", 30), "Dang nhap", Lib.repeatStr("-", 25));
            System.out.println("1. Dang nhap");
            System.out.println("2. Dang ky");
            System.out.println("0. Thoat");
            switch (Lib.takeInputChoice(0,2))
            {
                case 1 -> {
                    Nguoi nguoi = shop.login();
                    boolean logout = false;
                    //Khong co tai khoan do
                    if(nguoi == null)
                        Lib.printError("Tai khoan khong ton tai");
                    //Nguoi quan ly (admin)
                    else if(nguoi instanceof QuanLy)
                    {
                        while(true)
                        {
                            System.out.printf("+%-30s%-5s%-25s+\n", Lib.repeatStr("-", 30), "Admin", Lib.repeatStr("-", 25));
                            System.out.printf("%-20s%-15s%-25s\n", Lib.repeatStr("*", 20), Lib.toBlueText("Xin chao admin " ), Lib.repeatStr("*", 25));
                            System.out.println("1. Xem danh sach nhan vien");
                            System.out.println("2. Xem danh sach nha san xuat");
                            System.out.println("3. Xem danh sach nha cung cap");
                            System.out.println("0. Dang xuat");
                            switch (Lib.takeInputChoice(0,3))
                            {
                                case 1 -> {
                                    shop.menuDanhSachNhanVien();
                                    Lib.save(shop, "dbNguoi");
                                }
                                case 2 -> {
                                    danhSachNSX.menu();
                                    Lib.save(danhSachNSX, "dbNSX");
                                }
                                case 3 -> {
                                    dsncc.menuNhacc();
                                    Lib.save(dsncc, "dbNhaCungCap");
                                }
                                case 0 -> logout = true;
                            }
                            if(logout)
                                break;
                            Lib.clearScreen();
                        }
                    }
                    else if(nguoi instanceof NhanVien)
                    {
                        //Nhan vien thu kho
                        if(nguoi instanceof NhanVienThuKho)
                        {
                            while(true){
                                System.out.printf("+%-30s%-5s%-25s+\n", Lib.repeatStr("-", 30), "Nhan vien thu kho", Lib.repeatStr("-", 25));
                                System.out.printf("%-20s%-15s%-25s\n", Lib.repeatStr("*", 20), Lib.toBlueText("Xin chao " + nguoi.getHoTen()), Lib.repeatStr("*", 25));
                                System.out.println("1. Xem cac phieu xuat");
                                System.out.println("2. Xem cac phieu nhap");
                                System.out.println("3. Xem danh sach dien thoai");
                                System.out.println("0. Dang xuat");
                                switch (Lib.takeInputChoice(0, 3)){
                                    case 1 -> {
                                        dsPhieuXuat.menu(nguoi, danhSachHoaDon);
                                        Lib.save(dsPhieuXuat, "dbPhieuXuat");
                                        Lib.save(danhSachHoaDon, "dbHoaDon");
                                    }
                                    case 2 -> {
                                        dsPhieuNhap.menu(danhSachDT, nguoi, shop, dsncc);
                                        Lib.save(dsPhieuNhap, "dbPhieuNhap");
                                        Lib.save(danhSachDT, "dbDienThoai");
                                    }
                                    case 3 -> {
                                        danhSachDT.menu(danhSachNSX, dsncc);
                                        Lib.save(danhSachDT, "dbDienThoai");
                                    }
                                    case 0 -> logout = true;
                                }
                                if(logout)
                                    break;
                                Lib.clearScreen();
                            }
                        }
                        //Nhan vien ban hang
                        else
                        {
                            while(true){
                                System.out.printf("+%-30s%-5s%-25s+\n", Lib.repeatStr("-", 30), "Nhan vien ban hang", Lib.repeatStr("-", 25));
                                System.out.printf("%-20s%-15s%-25s\n", Lib.repeatStr(" ", 20), Lib.toBlueText("Xin chao " + nguoi.getHoTen()), Lib.repeatStr(" ", 25));
                                System.out.println("1. Quan ly hoa don");
                                System.out.println("2. Quan ly khach hang");
                                System.out.println("3. Thong ke cac hoa don");
                                System.out.println("4. Thong ke cac mat hang da ban");
                                System.out.println("0. Dang xuat");
                                switch (Lib.takeInputChoice(0, 4)){
                                    case 1 -> {
                                        danhSachHoaDon.menuHD(danhSachDT, nguoi, shop, dsPhieuXuat);
                                        Lib.save(danhSachHoaDon, "dbHoaDon");
                                        Lib.save(dsPhieuXuat, "dbPhieuXuat");
                                    }
                                    case 2 -> {
                                        shop.menuDanhSachKhachHang();
                                        Lib.save(shop, "dbNguoi");
                                    }
                                    case 3 -> danhSachHoaDon.menuThongKeHoaDon(danhSachDT, nguoi, shop);
                                    case 4 -> danhSachHoaDon.menuThongKeMatHang(danhSachDT, danhSachNSX);
                                    case 0 -> logout = true;
                                }
                                if(logout)
                                    break;
                                Lib.clearScreen();
                            }
                        }
                    }
                    //Khach hang
                    else if(nguoi instanceof KhachHang)
                    {
                        do
                        {
                            System.out.printf("+%-30s%-5s%-25s+\n", Lib.repeatStr("-", 30), "Khach hang", Lib.repeatStr("-", 25));
                            System.out.printf("%-20s%-15s%-25s\n", Lib.repeatStr(" ", 20), Lib.toBlueText("Xin chao " + nguoi.getHoTen()), Lib.repeatStr(" ", 25));
                            System.out.println("1. Xem danh sach hoa don");
                            System.out.println("0. Thoat");
                            switch (Lib.takeInputChoice(0, 1))
                            {
                                case 1 -> {
                                    danhSachHoaDon.menuHD(danhSachDT, nguoi, shop, dsPhieuXuat);
                                    Lib.save(danhSachHoaDon, "dbHoaDon");
                                    Lib.save(danhSachDT, "dbDienThoai");
                                }
                                case 0 -> logout = true;
                            }
                            if(!logout)
                                Lib.clearScreen();
                        }while (!logout);
                    }
                    Lib.clearScreen();
                }
                //Dang ky tai khoan khach hang
                case 2 -> {
                    System.out.printf("+%-30s%-5s%-25s+\n", Lib.repeatStr("-", 30), "Dang ky", Lib.repeatStr("-", 25));
                    shop.taoNguoi("KhachHang");
                    Lib.printMessage("Ban da dang ky xong");
                    Lib.save(shop, "dbNguoi");
                }
                //Thoat chuong trinh
                case 0 -> {exit = true;}
            }

            if(exit)
                break;
        }

        Lib.printMessage("Chuong trinh da ket thuc");
    }
    


}
