									 /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package QuanLyBanDienThoai;
//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 
import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class DanhSachChiTietHoaDon implements Serializable {
    private ArrayList<ChiTietHoaDon> cthd = new ArrayList<>();

    public ChiTietHoaDon timKiemTheoIDHoaDon(String id)
    {
        return cthd.stream().filter(x -> x.getMadienthoai().equals(id)).findFirst().orElse(null);
    }

    public String nhapMaDienThoai(DanhSachDT danhSachDT)
    {
        do {
            String madienthoai = Lib.takeStringInput("Nhap ma dien thoai:");
            if(danhSachDT.timkiemmaDienThoai(madienthoai) == -1)
            {
                Lib.printError("Khong co ma dien thoai nay");
            }else
                return madienthoai;
        }while (true);

    }

    //Nhap chi tiet hoa don
    public void NhapCTHD(DanhSachDT danhSachDT){
       danhSachDT.xuatDS();
       boolean stop = false;
       do{
           String madienthoai = nhapMaDienThoai(danhSachDT);
           DienThoai dienThoai = danhSachDT.getListDT()[danhSachDT.timkiemmaDienThoai(madienthoai)];
           int sluong = Lib.takeIntegerInput("Nhap so luong:");
           int gia = dienThoai.getgiathanh();
           if(!dienThoai.mua(sluong))
           {
               Lib.printError("Khong the mua");
               System.out.println("Trong kho chi con " + dienThoai.getSoLuong());
               continue;
           }

           boolean daCo = false;
           for(ChiTietHoaDon chiTietHoaDon : cthd)
           {
               if(chiTietHoaDon.getMadienthoai().equals(madienthoai))
               {
                   chiTietHoaDon.setSluong(chiTietHoaDon.getSluong() + sluong);
                   daCo = true;
               }
           }

           if(!daCo)
               cthd.add(new ChiTietHoaDon(madienthoai,sluong,gia));

           System.out.println("1. Mua tiep");
           System.out.println("0. Dat hang");
           if(Lib.takeInputChoice(0, 1) == 0)
               stop = true;


       }while(!stop);
   }
    //┘ └ ┌ ┐ ├ ┤ ┴ ┬ ┼ │ ─
   public void XuatCTHD()
   {
        int length = 60 - "Chi tiet hoa don".length();
        System.out.printf("│%-50s%-65s│ \n", Lib.repeatStr(" ", 50), "Chi tiet hoa don" + Lib.repeatStr(" ", length));
        System.out.printf("│%-20s┌%-20s┬%-20s┬%-25s─┐%-25s│ \n", Lib.repeatStr(" ", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 25), Lib.repeatStr(" ", 25));
        System.out.printf("│%-20s│%-20s│%-20s│%-25s │%-25s│ \n", Lib.repeatStr(" ", 20), "Ma dien thoai","So luong","Gia", Lib.repeatStr(" ", 25));
        System.out.printf("│%-20s├%-20s┼%-20s┼%-25s─┤%-25s│ \n", Lib.repeatStr(" ", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 25), Lib.repeatStr(" ", 25));
        for (ChiTietHoaDon chiTietHoaDon : cthd) {
            System.out.printf("│%-20s│%-20s│%-20s│%-25s │%-25s│ \n", Lib.repeatStr(" ", 20), chiTietHoaDon.getMadienthoai(),chiTietHoaDon.getSluong(),chiTietHoaDon.getGia(), Lib.repeatStr(" ", 25));
        }
    }

    public void delete(ChiTietHoaDon chiTietHoaDon)
    {
        cthd.remove(chiTietHoaDon);
    }

   public int tinhTongTien(){
        int sumMoney = 0;
        for (ChiTietHoaDon ChiTietHoaDonHoaDon : cthd)
        {
            sumMoney += ChiTietHoaDonHoaDon.getGia()*ChiTietHoaDonHoaDon.getSluong();
        }
        return sumMoney;
    }

    public ArrayList<ChiTietHoaDon> getCthd() {
        return cthd;
    }

    public void setCthd(ArrayList<ChiTietHoaDon> cthd) {
        this.cthd = cthd;
    }
   
}