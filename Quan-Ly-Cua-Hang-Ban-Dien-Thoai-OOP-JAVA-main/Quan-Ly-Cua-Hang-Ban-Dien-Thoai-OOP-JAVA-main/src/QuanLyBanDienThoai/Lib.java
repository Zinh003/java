									 package QuanLyBanDienThoai;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 
public class Lib implements Serializable{
    public static final String TEXT_RESET = "\u001B[0m";
    public static final String TEXT_RED = "\u001B[31m";
    public static final String TEXT_GREEN = "\u001B[32m";
    public static final String TEXT_BLUE = "\u001B[34m";
    public static final String TEXT_YELLOW = "\u001B[33m";

    //Dung la lap lai chuoi str voi n lan
    static String repeatStr(String str, int n) {
        return String.join("", Collections.nCopies(n, str));
    }

    //Nhan input float
    public static float takeFloatInput(String nhapGi){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print(nhapGi);
            try{
                return Float.parseFloat(sc.nextLine());
            }catch (NumberFormatException e){
                Lib.printError("Ban chi duoc phep nhap so");
            }
        }
    }

    //Nhan input int
    public static int takeIntegerInput(String nhapGi){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print(nhapGi);
            try{
                int input = Integer.parseInt(sc.nextLine());
                if(input <= 0)
                    Lib.printError("Khong chap nhan so <= 0");
                else
                    return input;
            }catch (NumberFormatException e){
                Lib.printError("Ban chi duoc phep nhap so");
            }
        }
    }
    
    public static int takeSoLuongCanTao(String nhapGi)
    {
        int num;
        while(true)
        {
            num = Lib.takeIntegerInput(nhapGi);
            if(num > 5)
            {
                Lib.printMessage("So luong cua ban hoi nhieu");
                System.out.println("1. Tiep tuc");
                System.out.println("2. Nhap lai");
                if(Lib.takeInputChoice(1,2) == 1)
                    return num;
                else
                    continue;
            }
            break;
        }
        return num;
    }
    

    //Nhan input String
    public static String takeStringInput(String nhapGi)
    {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print(nhapGi);
            try{
                String input = sc.nextLine();
                if(input.isEmpty())
                    Lib.printError("Ban chua co nhap gi het");
                else if(input.length() > 14)
                    Lib.printError("Chieu dai chuoi vuot qua 14");
                else
                    return input;
            }catch (NoSuchElementException  e){
                Lib.printError("Ban chua co nhap gi het");
            }
        }
    }

    //Nhan lua chon voi khoang tu min toi max [min, max]
    public static int takeInputChoice(int min, int max){
        String choice;
        Scanner sc = new Scanner(System.in);
        int sln = 0;
        while(true){
            if(sln == 0)
                System.out.print("Nhap lua chon: ");
            else if(sln < 2)
                System.out.print("Nhap lai lua chon: ");
            else
                System.out.print("Hay nhin lai lua chon roi nhap -_- : ");
            choice = sc.nextLine();
            try{
                int result = Integer.parseInt(choice);
                if(result >= min && result <= max)
                    return result;
                printError("Lua chon cua ban khong dung lam");
            }catch (NumberFormatException e){
                Lib.printError("Ban chi duoc phep nhap so");
            }
            sln++;
        }
    }

    public static String takeDateInput(String nhapGi)
    {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print(nhapGi);
            try{
                String input = sc.nextLine();
                if(input.isEmpty())
                    Lib.printError("Ban chua co nhap gi het");
                else if(input.length() > 14)
                    Lib.printError("Chieu dai chuoi vuot qua 14");
                else if(!checkDate(input))
                    Lib.printError("Ngay khong dung dinh dang");
                else
                    return input;
            }catch (NoSuchElementException  e){
                Lib.printError("Ban chua co nhap gi het");
            }
        }
    }

    public static String takePhoneNumberInput(String nhapGi)
    {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print(nhapGi);
            try{
                String input = sc.nextLine();
                int check = Integer.parseInt(input);
                if(input.isEmpty())
                    Lib.printError("Ban chua co nhap gi het");
                else if(input.length() > 14)
                    Lib.printError("Chieu dai chuoi vuot qua 14");
                else
                    return input;
            }catch (NoSuchElementException  e){
                Lib.printError("Ban chua co nhap gi het");
            }catch (NumberFormatException e) {
                Lib.printError("Dien thoai chi chap nhan so");
            }
        }
    }

    //Load file tham so obj la obj la can load. Tra ve null neu loi va obj neu dung
    public static Object load(Object obj, String filename)
    {
        try
        {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename));
            obj = ois.readObject();
        } catch (IOException | ClassNotFoundException | NullPointerException | NoClassDefFoundError IOE){
            printError("Load " + filename +  " that bai => tao du lieu mac dinh");
            return null;
        }
        printMessage("Load " + filename +  " thanh cong");
        return obj;
    }

    //Save file tham so obj la obj can save
    public static void save(Object obj, String filename)
    {
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename));
            oos.writeObject(obj);
            Lib.printMessage("Save "  + filename + " thanh cong");
        } catch (IOException e) {
            e.printStackTrace();
            Lib.printError("Save " + filename +  " that bai");
        }
    }

    //Tra ve ngay thang nam hien tai
    public static String getDateNow() {
        LocalDate date = LocalDate.now();
        return date.getDayOfMonth() + "/" + date.getMonthValue() + "/" + date.getYear();
    }

    //Dung de clear console
    public static void clearScreen()
    {
        Lib.printMessage("Nhap bat ky de tiep tuc");
        Scanner cn = new Scanner(System.in);
        cn.nextLine();
        System.out.printf("%5s", repeatStr("\n", 5));
    }

    //Hien thi tin nhan voi text mau xanh
    public static void printMessage(String message)
    {
        System.out.printf("%30s " + TEXT_GREEN + " *** %s *** " + TEXT_RESET + " %30s%n", Lib.repeatStr(" ", 30), message, Lib.repeatStr(" ", 30));
    }

    //Hien thi loi voi text mau do
    public static void printError(String message)
    {
        System.out.printf("%30s " + TEXT_RED + " *** %s *** " + TEXT_RESET + " %30s%n", Lib.repeatStr(" ", 30), message, Lib.repeatStr(" ", 30));
    }

    public static boolean checkDate(String date)
    {

        try
        {
            String []part = date.split("/");
            int day = Integer.parseInt(part[0]);
            int month = Integer.parseInt(part[1]);
            int year = Integer.parseInt(part[2]);
            if(day <= 0 || day > 31)
                return false;
            if(month <= 0 || month >= 13)
                return false;
            return year > 0 && year < 10000;
        } catch (NumberFormatException | IndexOutOfBoundsException e)
        {
            return false;
        }
    }

    public static String toBlueText(String text)
    {
        return TEXT_BLUE + text + TEXT_RESET;
    }

    public static String toGreenText(String text)
    {
        return TEXT_GREEN + text + TEXT_RESET;
    }

    public static String toYellowText(String text)
    {
        return TEXT_YELLOW + text + TEXT_RESET;
    }

    public static String nhapIDNhaCungCap(DanhSachNhaCungCap dsncc)
    {
        String idncc;
        do {
            dsncc.xuatDS();
            idncc = Lib.takeStringInput("Nhap ID nha cung cap: ");
            if(dsncc.timKiemTheoID(idncc) == null)
                printError("Khong co nha cung cap nay");
            else
                return idncc;
        }while(true);
    }

    public static String nhapIDNhanVien(Shop shop, String dk)
    {
        boolean can;
        String idnv;
        do {
            can = true;
            idnv = Lib.takeStringInput("Nhap ID nhan vien: ");
            if(shop.timKiemTheoID(idnv, dk) == null)
            {
                System.out.println("1. Nhap lai");
                System.out.println("2. Dung lai");
                switch (Lib.takeInputChoice(1, 2))
                {
                    case 1 -> {can = false;}
                    case 2 -> {return "stop";}
                }
            }
        }while(!can);
        return idnv;
    }

    public static String nhapIDKhachHang(Shop shop, String dk)
    {
        boolean can;
        String idnv;
        do {
            can = true;
            idnv = Lib.takeStringInput("Nhap ID Khach hang: ");
            if(shop.timKiemTheoID(idnv, dk) == null)
            {
                System.out.println("1. Xem danh sach va nhap lai");
                System.out.println("2. Dung lai");
                switch (Lib.takeInputChoice(1, 2))
                {
                    case 1 -> {
                        shop.xuatTieuDeKhachHang();
                        shop.inDanhSachKhangHang();
                        can = false;
                    }
                    case 2 -> {
                        return "stop";
                    }
                }
            }
        }while(!can);
        return idnv;
    }

    public static boolean kiemTraKhoangThoiGian(String from, String between, String to)
    {
        Date dateFrom;
        Date dateTo;
        Date dateBetween;
        try {
            dateFrom = new SimpleDateFormat("dd/MM/yyyy").parse(from);
            dateTo = new SimpleDateFormat("dd/MM/yyyy").parse(to);
            dateBetween = new SimpleDateFormat("dd/MM/yyyy").parse(between);
        } catch (ParseException e) {return false;}

        return dateBetween.after(dateFrom) && dateBetween.before(dateTo);
    }

    public static boolean subStrInStrIgnoreCase(String str, String subStr)
    {
        return str.toLowerCase(Locale.ROOT).contains(subStr.toLowerCase(Locale.ROOT));
    }

    public static void main(String[] args) {

    }
}
