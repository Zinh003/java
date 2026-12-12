									 package QuanLyBanDienThoai;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 

public class DanhSachDT implements Serializable, DanhSach {

	protected DienThoai[] listDT;
	private int count = 0;

	public DanhSachDT() {
		listDT = new DienThoai[5];
		listDT[0] = new Apple(getID(), "Iphone X", "NSX001", "Pink", 15200, "10", "Meow", 200);
		listDT[1] = new Samsung(getID(), "SamSung Galaxy", "NSX002", "Blue", 12500, "10", "Fish", 150);
		listDT[2] = new Oppo(getID(), "Oppo A95", "NSX003", "Red", 9640, "10", "Fish", 120);
		listDT[3] = new Nokia(getID(), "Nokia G10", "NSX004", "Black", 7840, "10", "Meow", 80);
		listDT[4] = new Apple(getID(), "Iphone Xs Max", "NSX001", "Purple", 21000, "11", "Meow", 100);
	}
	
	public void setDienThoai(DienThoai[]dt) {
		this.listDT =dt;
	}
	public DienThoai[]dt(){
		return listDT;
	}
	public void setsoLuong(int soLuong) {
		listDT = Arrays.copyOf(listDT, soLuong);
	}
	public int getsoLuong() {
		return listDT.length;
	}

	public String getID()
	{
		count++;
		Integer a = count;
		String str = a.toString();
		while(str.length() != 3)
			str = "0" + str;
		str = "DT" + str;
		return str;
	}

	public void xuatTieuDe()
	{
		String smaDienThoai, stenDienThoai, smaNSX, scolor, sgiathanh, smaNhaCungCap;
		smaDienThoai = "Ma Dien Thoai";
		stenDienThoai = "Ten Dien Thoai";
		smaNSX = "Ma Nha San Xuat";
		scolor = "Mau sac";
		sgiathanh = "Gia thanh";
		smaNhaCungCap = "Ma Nha Cung Cap";
		System.out.format("┌%-15s┬%-18s┬%-15s┬%-10s┬%-15s┬%-15s┬%-15s┬%-15s┐%n", Lib.repeatStr("─", 15),
				Lib.repeatStr("─", 18), Lib.repeatStr("─", 15), Lib.repeatStr("─", 10),
				Lib.repeatStr("─", 15), Lib.repeatStr("─", 15), Lib.repeatStr("─", 15),
				Lib.repeatStr("─", 15));
		System.out.format("│%-15s│%-18s│%-15s│%-10s│%-15s│%-15s│%-15s│%-15s│%n",smaDienThoai,stenDienThoai,
				smaNSX,scolor,sgiathanh,smaNhaCungCap, "He dieu hanh", "Ton kho");
		System.out.format("├%-15s┼%-18s┼%-15s┼%-10s┼%-15s┼%-15s┼%-15s┼%-15s┤%n", Lib.repeatStr("─", 15),
				Lib.repeatStr("─", 18), Lib.repeatStr("─", 15), Lib.repeatStr("─", 10),
				Lib.repeatStr("─", 15), Lib.repeatStr("─", 15), Lib.repeatStr("─", 15),
				Lib.repeatStr("─", 15));
	}

	public void xuatDS() {
		if (getsoLuong() <= 0) {
			Lib.printError("Khong co Dien Thoai nao trong danh sach! ");
			return;
		}
		xuatTieuDe();
		for(int i = 0; i < listDT.length; i++) {
			listDT[i].xuatThongTin();
		}
	}

	public String nhapMaNSX(DanhSachNSX danhSachNSX)
	{
		boolean check;
		String mansx;
		danhSachNSX.xuatDS();
		do {
			check = false;
			mansx = Lib.takeStringInput("Nhap ma san xuat: ");
			if(danhSachNSX.timkiemNSX(mansx) == -1)
				Lib.printError("Khong co ma san xuat nay ");
		}while (check);
		return mansx;
	}
	
	public void themDT(DanhSachNSX danhSachNSX, DanhSachNhaCungCap dsncc) {
		String madt = getID();
		String mansx = nhapMaNSX(danhSachNSX);
		if(mansx.equals("stop"))
			return;
		String mancc = Lib.nhapIDNhaCungCap(dsncc);
		listDT = Arrays.copyOf(listDT, getsoLuong() + 1);

		switch(danhSachNSX.timKiemTheoID(mansx).gettenNSX())
		{
			case "Apple" -> listDT[getsoLuong()-1] = new Apple();
			case "SamSung" -> listDT[getsoLuong()-1] = new Samsung();
			case "Oppo" -> listDT[getsoLuong()-1] = new Oppo();
			case "Nokia" -> listDT[getsoLuong()-1] = new Nokia();
		}
		listDT[getsoLuong()-1].nhap(madt, mansx, mancc);
	}
	
	public int timkiemmaDienThoai(String maDienThoai) {
		for(int i = 0; i < listDT.length; i++) {
			if(listDT[i].getmaDienThoai().equals(maDienThoai)) {
				return i;
			}
		}
		return -1;
	}
	
	public void xoaDT() {
		if(getsoLuong() == 0)
		{
			Lib.printError("Danh sach dang rong");
			return;
		}

		String maDienThoai = Lib.takeStringInput("Nhap ma dien thoai can xoa: ");
		int index = timkiemmaDienThoai(maDienThoai);
		if(index == -1) {
			Lib.printError("Khong co ma dien thoai nay ");
		}else {
			for(int i = index; i < listDT.length-1; i++) {
				listDT[i] = listDT[i+1];
			}
			listDT[listDT.length-1] = null;
			listDT = Arrays.copyOf(listDT, listDT.length-1);
		}
	}
	
	public void search()
	{
		String tuKhoa = Lib.takeStringInput("Nhap tu khoa can tim: ");
		DienThoai []dsdt = new DienThoai[listDT.length];

		int gia;
		try {gia = Integer.parseInt(tuKhoa);}
		catch (NumberFormatException e){gia = Integer.MIN_VALUE;}

		int index = 0;
		for(DienThoai dienThoai : listDT)
		{
			if(dienThoai.getmaDienThoai().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					dienThoai.gettenDienThoai().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					dienThoai.getmaNhaCungCap().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					dienThoai.getmaNSX().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					dienThoai.getcolor().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					dienThoai.getheDieuHanh().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					dienThoai.getheDieuHanh().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					dienThoai.getgiathanh() == gia
			)
			{
				dsdt[index++] = dienThoai;
			}
		}

		System.out.println(Lib.toBlueText("Ket qua tim kiem theo tu khoa: ")  + Lib.toGreenText(tuKhoa));
		if(index == 0)
			Lib.printError("Khong tim duoc tu khoa nay trong danh sach");
		else
		{
			xuatTieuDe();
			for(int i = 0; i < index; i++)
				dsdt[i].xuatThongTin();
		}
	}

	public DienThoai[] getListDT() {
		return listDT;
	}

	public void setListDT(DienThoai[] listDT) {
		this.listDT = listDT;
	}

	public void menuSua(DanhSachNSX danhSachNSX, DanhSachNhaCungCap dsncc)
	{
		if(getsoLuong() == 0)
		{
			Lib.printError("Danh sach dang rong");
			return;
		}
		String id = Lib.takeStringInput("Nhap ma dien thoai can sua : ");
		int index = timkiemmaDienThoai(id);
		if(index == -1)
			Lib.printError("Khong tim thay");
		else
		{
			boolean outChaneDT;
			do {
				xuatTieuDe();
				getListDT()[index].xuatThongTin();
				outChaneDT = false;
				System.out.println("1. Sua ten dien thoai");
				System.out.println("2. Sua ma NSX");
				System.out.println("3. Sua mau");
				System.out.println("4. Sua gia thanh");
				System.out.println("5. Sua nha cung cap");
				System.out.println("0. Thoat sua");
				switch (Lib.takeInputChoice(0,5))
				{
					case 1 -> {
						String ten = Lib.takeStringInput("Nhap ten DT moi: ");
						getListDT()[index].settenDienThoai(ten);
					}
					case 2 -> {
						getListDT()[index].setmaNSX(nhapMaNSX(danhSachNSX));}
					case 3 -> {
						getListDT()[index].setcolor(Lib.takeStringInput("Nhap mau moi: "));}
					case 4 -> {
						getListDT()[index].setgiathanh(Lib.takeIntegerInput("Nhap gia thanh moi: "));}
					case 5 -> {
						getListDT()[index].setmaNhaCungCap(Lib.nhapIDNhaCungCap(dsncc));}
					case 0 -> {outChaneDT = true;}
				}
				if(!outChaneDT)
					Lib.clearScreen();
			}while(!outChaneDT);
		}
	}

	public void menu(DanhSachNSX danhSachNSX, DanhSachNhaCungCap dsncc)
	{
		while(true) {
			xuatDS();
			System.out.println("1. Them dien thoai");
			System.out.println("2. Tim kiem trong bang");
			System.out.println("3. Xoa dien thoai");
			System.out.println("4. Sua");
			System.out.println("0. Thoat");
			boolean out = false;
			switch (Lib.takeInputChoice(0, 4)) {
				case 1 -> themDT(danhSachNSX, dsncc);
				case 2 -> search();
				case 3 -> xoaDT();
				case 4 -> menuSua(danhSachNSX, dsncc);
				case 0 -> out = true;
			}
			if(out)
				break;
			Lib.clearScreen();
		}
	}

}
