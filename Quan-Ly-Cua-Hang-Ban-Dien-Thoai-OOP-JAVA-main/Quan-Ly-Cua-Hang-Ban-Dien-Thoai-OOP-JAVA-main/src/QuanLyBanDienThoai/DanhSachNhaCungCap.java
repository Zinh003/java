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
public class DanhSachNhaCungCap implements Serializable, DanhSach {
    private ArrayList<NhaCungCap> listNhaCungCap = new ArrayList<>();
    private int count = 0;

    //Khởi tạo các nhà cung cấp mặc định
    public DanhSachNhaCungCap()
    {
        listNhaCungCap.add(new NhaCungCap("Meow","TPHCM","9045495", "Meow@email", getID()));
        listNhaCungCap.add(new NhaCungCap("Fish","Ha Noi","549844", "Fish@email", getID()));
    }

    //Lấy mã nhà cung cấp tiếp theo
    public String getID()
    {
        count++;
        Integer a = count;
        String str = a.toString();
        while(str.length() != 3)
            str = "0" + str;
        str = "NCC" + str;
        return str;
    }

    // Nhập danh sách nhà cung cấp
    public void themncc(){
        System.out.println(Lib.toBlueText("-------Nhap nha cung cap moi------"));
        String tencc = Lib.takeStringInput("Ten nha cung cap:");
        String diachi = Lib.takeStringInput("Dia chi: ");
        String sdt = Lib.takeStringInput("So dien thoai lien lac: ");
        String email = Lib.takeStringInput("Email: ");
        String macc = getID();

        listNhaCungCap.add(new NhaCungCap(tencc,diachi,sdt,email,macc));
    }

    public void xuatTieuDe()
    {
        System.out.printf("┌%-20s┬%-20s┬%-20s┬%-20s┬%-20s┐ \n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20));
        System.out.printf("│%-20s│%-20s│%-20s│%-20s│%-20s│ \n","Ma nha cung cap","Ten nha cung cap","Dia chi","So dien thoai","Email");
        System.out.printf("├%-20s┼%-20s┼%-20s┼%-20s┼%-20s┤ \n", Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20));
    }

    //Xuất danh sách nhà cung cấp
    public void xuatDS(){
        System.out.println(Lib.toBlueText("------Danh sach nha cung cap-------"));
        xuatTieuDe();
        for(NhaCungCap nhaCungCap : listNhaCungCap){
            nhaCungCap.xuatThongTin();
        }
    }

    //Sửa thông tin nhà cung cấp
    public void suaNcc(){
        String id = Lib.takeStringInput("-Ma nha cung cap can sua: ");
        NhaCungCap nhaCungCap = timKiemTheoID(id);
        if(nhaCungCap != null)
        {
            boolean out = false;
            do {
                xuatTieuDe();
                nhaCungCap.xuatThongTin();
                System.out.println(Lib.toBlueText("---------Sua thong tin nha cung cap-------"));
                System.out.println("1. Sua ten nha cung cap");
                System.out.println("2. Sua dia chi");
                System.out.println("3. Sua so dien thoaai");
                System.out.println("4. Sua email");
                System.out.println("0. Thoat");
                switch (Lib.takeInputChoice(0, 4))
                {
                    case 1 -> nhaCungCap.setTen(Lib.takeStringInput("Nhap ten moi: "));
                    case 2 -> nhaCungCap.setDiaChi(Lib.takeStringInput("Nhap dia chi moi: "));
                    case 3 -> nhaCungCap.setSdt(Lib.takeStringInput("Nhap dien thoai moi: "));
                    case 4 -> nhaCungCap.setEmail(Lib.takeStringInput("Nhap email moi: "));
                    case 0 -> out = true;
                }
                if(!out)
                    Lib.clearScreen();
            }while (!out);
        }
    }

    public NhaCungCap timKiemTheoID(String id)
    {
        for(NhaCungCap nhaCungCap : listNhaCungCap)
            if(nhaCungCap.getMaNCC().equals(id))
                return nhaCungCap;
        return null;
    }

    //Xóa nhà cung cấp
    public void xoaNcc(){
        String id = Lib.takeStringInput("Ten nha cung cap can xoa: ");
        NhaCungCap find = timKiemTheoID(id);

        if(find != null){
            listNhaCungCap.remove(find);
            Lib.printMessage("Nha cung cap da xoa khoi danh sach");
        }else{
            Lib.printError("Nha cung cap không có trong danh sach");
        }
    }

    public void timKiem()
    {
        String tuKhoa = Lib.takeStringInput("Nhap tu khoa can tim: ");
        ArrayList<NhaCungCap> listFilter = new ArrayList<>();
        for(NhaCungCap nhaCungCap : listNhaCungCap)
        {
            if(
                    nhaCungCap.getMaNCC().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                    nhaCungCap.getDiaChi().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                    nhaCungCap.getEmail().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                    nhaCungCap.getTen().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
                    nhaCungCap.getSdt().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT))
            )
            {
                listFilter.add(nhaCungCap);
            }
        }

        System.out.println(Lib.toBlueText("Ket qua tim kiem theo tu khoa: ")  + Lib.toGreenText(tuKhoa));
        if(listFilter.isEmpty())
            Lib.printError("Khong tim được tu khoa này trong danh sach");
        else
        {
            xuatTieuDe();
            for(NhaCungCap nhaCungCap : listFilter)
                nhaCungCap.xuatThongTin();
        }
    }

    public void menuNhacc(){
        boolean out = false;
        do{
            xuatDS();
            System.out.println(Lib.toBlueText("----------MENU NHA CUNG CAP------------"));
            System.out.println("1. Them nha cung cap moi");
            System.out.println("2. Sua thong tin nha cung cap");
            System.out.println("3. Xoa nha cung cap");
            System.out.println("4. Tim kiem trong bang");
            System.out.println("0. Thoat menu");
            switch (Lib.takeInputChoice(0, 4)) {
                case 1 -> themncc();
                case 2 -> suaNcc();
                case 3 -> xoaNcc();
                case 4 -> timKiem();
                case 0 -> out = true;
            }
            if(!out)
                Lib.clearScreen();
        }while(!out);
    }

    public ArrayList<NhaCungCap> getListNhaCungCap() {
        return listNhaCungCap;
    }

    public void setListNhaCungCap(ArrayList<NhaCungCap> listNhaCungCap) {
        this.listNhaCungCap = listNhaCungCap;
    }
}
