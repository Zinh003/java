									 package QuanLyBanDienThoai;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 
public class Shop implements Serializable{
    ArrayList<Nguoi> listNguoi;

    public Shop() {
        listNguoi = new ArrayList<>();
        taoNguoiQuanLy();
        Nguoi nvbh = new NhanVienBanHang(
                "nam", "huynh ngoc nam","idk", "1234",
                "08/08/8888", "Nam", "231512", "123", 100000);
        Nguoi nvtk = new NhanVienThuKho(
                "vu", "vu","idk", "4321",
                "08/08/8888", "Nam", "4325456", "123", 100000);
        Nguoi kh = new KhachHang(
                "minh", "ly minh","idk", "34234",
                "08/08/8888", "Nam", "354235", "123");
        Nguoi kh2 = new KhachHang(
                "sinh", "Duc Sinh","idk", "1235",
                "12/3/2288", "Nam", "42343", "123");
        listNguoi.add(nvbh);
        listNguoi.add(nvtk);
        listNguoi.add(kh);
        listNguoi.add(kh2);
    }

    public Nguoi login() {
        Lib.printMessage("Dang nhap");
        String id = Lib.takeStringInput("Nhap id: ");
        String pass = Lib.takeStringInput("Nhap password: ");
        return listNguoi.stream().filter(x -> x.id.equals(id) && x.password.equals(pass)).findAny().orElse(null);
    }

    private void taoNguoiQuanLy() {
        if (listNguoi.stream().filter(x -> x instanceof QuanLy).findAny().orElse(null) != null) {
            System.out.println("Cua hang chi co 1 nguoi quan ly");
            return;
        }
        Nguoi quanLy = new QuanLy(
                "admin", "Quang Vinh",
                "idk", "8565", "08/08/8888",
                "Nam", "85659712", "admin", Integer.MAX_VALUE);
        listNguoi.add(quanLy);
    }

    public Nguoi timKiemTheoID(String id)
    {
        return listNguoi.stream().filter(x -> x.id.equals(id)).findAny().orElse(null);
    }

    //dk = "KhachHang" | "NhanVienThuKho" | "NhanVienBanHang" | "NhanVien"
    public Nguoi timKiemTheoID(String id, String dk)
    {
        if(dk.equals("KhachHang"))
            return listNguoi.stream().filter(x -> x.id.equals(id) && x instanceof KhachHang).findFirst().orElse(null);
        else if(dk.equals("NhanVienThuKho"))
            return listNguoi.stream().filter(x -> x.id.equals(id) && x instanceof NhanVienThuKho).findFirst().orElse(null);
        else if(dk.equals("NhanVienBanHang"))
            return listNguoi.stream().filter(x -> x.id.equals(id) && x instanceof NhanVienBanHang).findFirst().orElse(null);
        else
            return listNguoi.stream().filter(x -> x.id.equals(id) && (x instanceof NhanVienBanHang || x instanceof NhanVienThuKho)).findFirst().orElse(null);
    }

    private String chonGioiTinh()
    {
        String gt = "";
        System.out.println("***Lua chon gioi tinh***");
        System.out.println("1. Nam");
        System.out.println("2. Nu");
        System.out.println("3. Khac");
        switch (Lib.takeInputChoice(1, 3))
        {
            case 1 -> {gt = "Nam";}
            case 2 -> {gt = "Nu";}
            case 3 -> {gt = "Khac";}
        }
        return gt;
    }

    //Tao nguoi voi lua chon. Choice = "KhachHang" | "NhanVien"
    public void taoNguoi(String choice) {
        String id;
        while (true) {
            id = Lib.takeStringInput("Nhap id: ");
            if (timKiemTheoID(id) != null) {
                Lib.printError("ID nay da co vui long chon ID khac");
            } else {
                break;
            }
        }

        String hoTen = Lib.takeStringInput("Nhap ho ten: ");
        String diaChi = Lib.takeStringInput("Nhap dia chi: ");
        String sdt = Lib.takePhoneNumberInput("Nhap so dien thoai: ");
        String ns = Lib.takeDateInput("Nhap ngay sinh: ");
        String gt = chonGioiTinh();
        String cmnd = Lib.takeStringInput("Nhap CMND: ");
        String pass = Lib.takeStringInput("Nhap password: ");

        if (choice.equals("KhachHang")) {
            Nguoi kh = new KhachHang(id, hoTen, diaChi, sdt, ns, gt, cmnd, pass);
            listNguoi.add(kh);
        } else if (choice.equals("NhanVien")) {
            int mucLuong = Lib.takeIntegerInput("Nhap muc luong: ");
            System.out.println("Chon chuc vu cua nhan vien");
            System.out.println("1. Nhan vien thu kho");
            System.out.println("2. Nhan vien ban hang");
            switch (Lib.takeInputChoice(1, 2))
            {
                case 1 -> {
                    Nguoi nhanVienThuKho = new NhanVienThuKho(id, hoTen, diaChi, sdt, ns, gt, cmnd, pass, mucLuong);
                    listNguoi.add(nhanVienThuKho);
                }
                case 2 -> {
                    Nguoi nhanVienBanHang = new NhanVienBanHang(id, hoTen, diaChi, sdt, ns, gt, cmnd, pass, mucLuong);
                    listNguoi.add(nhanVienBanHang);
                }
            }

        }
    }

    public void inDanhsachNhanVien() {
        int count = 0;

        xuatTieuDeNhanVien();
        for (Nguoi nguoi : listNguoi) {
            if (nguoi instanceof NhanVienBanHang || nguoi instanceof NhanVienThuKho)
            {
                nguoi.xuatThongTin();
                count++;
            }
        }
        if(count == 0)
            Lib.printError("Khong co nhan vien nao");
    }

    public void inDanhsachNhanVien(ArrayList<Nguoi> list) {
        int count = 0;
        xuatTieuDeNhanVien();
        for (Nguoi nguoi : list) {
            if (nguoi instanceof NhanVienBanHang || nguoi instanceof NhanVienThuKho)
            {
                nguoi.xuatThongTin();
                count++;
            }
        }
        if(count == 0)
            Lib.printError("Khong co nhan vien nao");
    }

    public void inDanhSachKhangHang() {
        int count = 0;

        xuatTieuDeKhachHang();
        for (Nguoi nguoi : listNguoi) {
            if (nguoi instanceof KhachHang)
            {
                nguoi.xuatThongTin();
                count++;
            }
        }
        if(count == 0)
            Lib.printError("Khong co khach hang nao");
    }

    public void xuatTieuDeKhachHang()
    {
        System.out.printf("┌%-16s┬%-16s┬%-16s┬%-10s┬%-10s┬%-10s┬%-9s┬%-16s┐%n",
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 16), Lib.repeatStr("─", 16),
                Lib.repeatStr("─", 10), Lib.repeatStr("─", 10), Lib.repeatStr("─", 10),
                Lib.repeatStr("─", 9), Lib.repeatStr("─", 16));

        System.out.printf("|%-16s|%-16s|%-16s|%-10s|%-10s|%-10s|%-9s|%-16s|%n",
                "ID khach hang", "Ho ten", "Dia chi", "SDT", "Ngay sinh", "Gioi tinh", "CMND", "Password");

        System.out.printf("├%-16s┼%-16s┼%-16s┼%-10s┼%-10s┼%-10s┼%-9s┼%-16s┤%n",
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 16), Lib.repeatStr("─", 16),
                Lib.repeatStr("─", 10), Lib.repeatStr("─", 10), Lib.repeatStr("─", 10),
                Lib.repeatStr("─", 9), Lib.repeatStr("─", 16));
    }

    public void xuatTieuDeNhanVien()
    {
        System.out.printf("┌%-16s┬%-16s┬%-16s┬%-10s┬%-10s┬%-10s┬%-9s┬%-16s┬%-10s┬%-16s┐%n",
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 16), Lib.repeatStr("─", 16),
                Lib.repeatStr("─", 10), Lib.repeatStr("─", 10), Lib.repeatStr("─", 10),
                Lib.repeatStr("─", 9), Lib.repeatStr("─", 16), Lib.repeatStr("─", 10),
                Lib.repeatStr("─", 16));

        System.out.printf("|%-16s|%-16s|%-16s|%-10s|%-10s|%-10s|%-9s|%-16s|%-10s|%-16s|%n",
                "ID nhan vien", "Ho ten", "Dia chi", "SDT", "Ngay sinh",
                "Gioi tinh", "CMND", "Password", "Muc luong", "Chuc vu");

        System.out.printf("├%-16s┼%-16s┼%-16s┼%-10s┼%-10s┼%-10s┼%-9s┼%-16s┼%-10s┼%-16s┤%n",
                Lib.repeatStr("─", 16), Lib.repeatStr("─", 16), Lib.repeatStr("─", 16),
                Lib.repeatStr("─", 10), Lib.repeatStr("─", 10), Lib.repeatStr("─", 10),
                Lib.repeatStr("─", 9), Lib.repeatStr("─", 16), Lib.repeatStr("─", 10),
                Lib.repeatStr("─", 16));
    }

    private void menuSua(Nguoi nguoi)
    {
        int max = 7;
        if(nguoi instanceof NhanVienBanHang || nguoi instanceof NhanVienThuKho)
            max = 8;
        boolean outChange;
        do {
            outChange = false;
            if(nguoi instanceof KhachHang)
                xuatTieuDeKhachHang();
            else
                xuatTieuDeNhanVien();
            nguoi.xuatThongTin();
            System.out.println("1. Sua ten");
            System.out.println("2. Sua dia chi");
            System.out.println("3. Sua SDT");
            System.out.println("4. Sua ngay sinh");
            System.out.println("5. Sua gioi tinh");
            System.out.println("6. Sua CMND");
            System.out.println("7. Sua password");
            if(nguoi instanceof NhanVienBanHang || nguoi instanceof NhanVienThuKho)
                System.out.println("8. Sua muc luong");
            System.out.println("0. Thoat sua");

            switch (Lib.takeInputChoice(0, max))
            {
                case 1 -> {nguoi.setHoTen(Lib.takeStringInput("Nhap ho ten moi: "));}
                case 2 -> {nguoi.setDiaChi(Lib.takeStringInput("Nhap dia chi moi: "));}
                case 3 -> {nguoi.setSDT(Lib.takePhoneNumberInput("Nhap SDT moi: "));}
                case 4 -> {nguoi.setNgaySinh(Lib.takeDateInput("Nhap ngay sinh moi: "));}
                case 5 -> {nguoi.setGioiTinh(chonGioiTinh());}
                case 6 -> {nguoi.setCMND(Lib.takeStringInput("Nhap CMND moi: "));}
                case 7 -> {nguoi.setPassword(Lib.takeStringInput("Nhap password moi: "));}
                case 8 -> {((NhanVien)nguoi).setMucLuong(Lib.takeIntegerInput("Nhap muc luong moi: "));}
                case 0 -> {outChange = true;}
            }
            if(!outChange)
                Lib.clearScreen();
        }while (!outChange);
    }

    public void timKiemTrongBang(String s)
    {
        String tuKhoa = Lib.takeStringInput("Nhap tu khoa: ");
        ArrayList<Nguoi> filter = new ArrayList<>();
        if(s.equals("KH"))
        {
            for(Nguoi nguoi : listNguoi)
            {
                if(nguoi instanceof KhachHang)
                {
                    if(
                            nguoi.getHoTen().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getCMND().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getNgaySinh().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getPassword().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getDiaChi().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getGioiTinh().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getSDT().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT))
                    )
                    {
                        filter.add(nguoi);
                    }
                }
            }

            System.out.println(Lib.toBlueText("Ket qua tim kiem theo tu khoa: ")  + Lib.toGreenText(tuKhoa));
            if(!filter.isEmpty())
            {
                xuatTieuDeKhachHang();
                for(Nguoi nguoi : filter)
                {
                    nguoi.xuatThongTin();
                }
            }
            else
                Lib.printError("Khong tim thay");
        }
        else
        {
            for(Nguoi nguoi : listNguoi)
            {
                if(nguoi instanceof NhanVien)
                {
                    if(
                            nguoi.getHoTen().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getCMND().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getNgaySinh().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getPassword().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getDiaChi().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getGioiTinh().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                            nguoi.getSDT().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT))
                    )
                    {
                        filter.add(nguoi);
                    }
                }
            }
            System.out.println(Lib.toBlueText("Ket qua tim kiem theo tu khoa: ")  + Lib.toGreenText(tuKhoa));
            if(!filter.isEmpty())
            {
                xuatTieuDeNhanVien();
                for(Nguoi nguoi : filter)
                {
                    nguoi.xuatThongTin();
                }
            }
            else
                Lib.printError("Khong tim thay");
        }





    }

    public void menuDanhSachKhachHang()
    {
        boolean out;
        do
        {
            out = false;
            inDanhSachKhangHang();
            System.out.println("1. Them khach hang");
            System.out.println("2. Tim kiem trong bang");
            System.out.println("3. Xoa khach hang");
            System.out.println("4. Sua");
            System.out.println("0. Thoat");
            switch (Lib.takeInputChoice(0, 4))
            {
                case 1 -> {taoNguoi("KhachHang");}
                case 2 -> timKiemTrongBang("KH");
                case 3 -> {
                    String id = Lib.takeStringInput("Nhap ID khach hang can xoa: ");
                    Nguoi obj = timKiemTheoID(id, "KhachHang");
                    if(obj == null)
                        Lib.printError("Khong tim thay");
                    else{
                        listNguoi.remove(obj);
                        Lib.printMessage("Xoa thanh cong");
                    }
                }
                case 4 -> {
                    String id = Lib.takeStringInput("Nhap ID khach hang can sua: ");
                    Nguoi obj = timKiemTheoID(id, "KhachHang");
                    if(obj == null)
                        Lib.printError("Khong tim thay");
                    else{
                        menuSua(obj);
                    }
                }
                case 0 -> {out = true;}
            }
            if(!out)
                Lib.clearScreen();
        }while(!out);
    }

    //dk = "NhanVienBanHang" | "NhanVienThuKho"
    private ArrayList<Nguoi> locDanhSachNhanVien(String dk)
    {
        ArrayList<Nguoi> result;
        if (dk.equals("NhanVienBanHang"))
            result = listNguoi.stream()
                    .filter(x -> x instanceof NhanVienBanHang)
                    .collect(Collectors.toCollection(ArrayList::new));
        else
            result = listNguoi.stream()
                    .filter(x -> x instanceof NhanVienThuKho)
                    .collect(Collectors.toCollection(ArrayList::new));
        if(result.toString().equals("[]"))
            return null;
        return result;
    }

    public void menuDanhSachNhanVien()
    {
        boolean out;
        do
        {
            out = false;
            inDanhsachNhanVien();
            System.out.println("1. Them nhan vien");
            System.out.println("2. Tim kiem trong bang");
            System.out.println("3. Xoa nhan vien");
            System.out.println("4. Sua");
            System.out.println("5. Loc theo chuc vu");
            System.out.println("0. Thoat");
            switch (Lib.takeInputChoice(0, 5))
            {
                case 1 -> {taoNguoi("NhanVien");}
                case 2 -> timKiemTrongBang("NV");
                case 3 -> {
                    String id = Lib.takeStringInput("Nhap ID nhan vien can xoa: ");
                    Nguoi obj = timKiemTheoID(id, "NhanVien");
                    if(obj == null)
                        Lib.printError("Khong tim thay");
                    else{
                        listNguoi.remove(obj);
                        Lib.printMessage("Xoa thanh cong");
                    }
                }
                case 4 -> {
                    String id = Lib.takeStringInput("Nhap ID nhan vien can sua: ");
                    Nguoi obj = timKiemTheoID(id, "NhanVien");
                    if(obj == null)
                        Lib.printError("Khong tim thay");
                    else{
                        menuSua(obj);
                    }
                }
                case 5 -> {
                    System.out.println("1. Loc theo nhan vien thu kho");
                    System.out.println("2. Loc theo nhan vien ban hang");
                    switch (Lib.takeInputChoice(1, 2))
                    {
                        case 1 -> {
                            ArrayList<Nguoi> list = locDanhSachNhanVien("NhanVienThuKho");
                            if(list != null)
                                inDanhsachNhanVien(list);
                            else
                                Lib.printError("Khong loc duoc");
                        }
                        case 2 -> {
                            ArrayList<Nguoi> list = locDanhSachNhanVien("NhanVienBanHang");
                            if(list != null)
                                inDanhsachNhanVien(list);
                            else
                                Lib.printError("Khong loc duoc");
                        }
                    }
                }
                case 0 -> {out = true;}
            }
            if(!out)
                Lib.clearScreen();
        }while(!out);
    }

}
