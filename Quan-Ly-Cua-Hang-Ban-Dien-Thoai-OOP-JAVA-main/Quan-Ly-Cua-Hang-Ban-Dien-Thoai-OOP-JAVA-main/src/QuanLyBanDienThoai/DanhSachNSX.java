									 package QuanLyBanDienThoai;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
//nhóm 21 tên dự án quản lý cửa hàng bán điện thoại 
public class DanhSachNSX implements Serializable, DanhSach {
	protected NhaSX[] nsxArray;
	private int count = 0;

	public DanhSachNSX() {
		nsxArray = new NhaSX[4];
		nsxArray[0] = new NhaSX(getID(), "Apple", "58495", "ABC", "Apple@email");
		nsxArray[1] = new NhaSX(getID(), "SamSung", "234", "EFG", "SamSung@email");
		nsxArray[2] = new NhaSX(getID(), "Oppo", "32423", "TIYM", "Oppo@email");
		nsxArray[3] = new NhaSX(getID(), "Nokia", "7656", "TEMK", "Nokia@email");
	}

	public String getID() {
		count++;
		Integer a = count;
		String str = a.toString();
		while (str.length() != 3)
			str = "0" + str;
		str = "NSX" + str;
		return str;
	}

	public void xuatTieuDe() {
		System.out.printf("┌%-20s┬%-20s┬%-20s┬%-20s┬%-20s┐%n",
				Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20),
				Lib.repeatStr("─", 20), Lib.repeatStr("─", 20));
		System.out.printf("│%-20s│%-20s│%-20s│%-20s│%-20s│%n", "Ma nha san xuat", "Ten nha san xuat", "SDT", "Dia chi", "Email");
		System.out.printf("├%-20s┼%-20s┼%-20s┼%-20s┼%-20s┤%n",
				Lib.repeatStr("─", 20), Lib.repeatStr("─", 20), Lib.repeatStr("─", 20),
				Lib.repeatStr("─", 20), Lib.repeatStr("─", 20));
	}

	public void xuatDS() {
		if (getSoLuong() <= 0) {
			Lib.printError("Khong co NSX nao trong danh sach! ");
			return;
		}
		xuatTieuDe();
		for (NhaSX nhaSX : nsxArray) {
			nhaSX.xuatNSX();
		}
	}

	public void themNSX() {
		nsxArray = Arrays.copyOf(nsxArray, getSoLuong() + 1);
		nsxArray[getSoLuong() - 1] = new NhaSX();
		nsxArray[getSoLuong() - 1].nhapNSX(getID());
	}

	public int timkiemNSX(String maNSX) {
		for (int i = 0; i < nsxArray.length; i++) {
			if (nsxArray[i].getmaNSX().equals(maNSX)) {
				return i;
			}
		}
		return -1;
	}

	public void xoaNSX() {
		String maNSX = Lib.takeStringInput("Nhap ma NSX can xoa: ");
		int index = timkiemNSX(maNSX);
		if (index == -1) {
			Lib.printError("Khong co ma NSX nay");
		} else {
			for (int i = index; i < nsxArray.length - 1; i++) {
				nsxArray[i] = nsxArray[i + 1];
			}
			nsxArray[nsxArray.length - 1] = null;
			nsxArray = Arrays.copyOf(nsxArray, nsxArray.length - 1);
		}
	}

	//Tim kiem tra ve object
	public NhaSX timKiemTheoID(String id) {
		for (NhaSX nhaSX : nsxArray) {
			if (nhaSX.getmaNSX().equals(id))
				return nhaSX;
		}
		return null;
	}

	public void menuSuaNSX() {
		String idsua = Lib.takeStringInput("Nhap ma nha san xuat can sua: ");
		NhaSX nhaSXsua = timKiemTheoID(idsua);
		if (nhaSXsua == null)
			Lib.printError("Khong tim thay");
		else {
			boolean outChange;
			do {
				outChange = false;
				xuatTieuDe();
				nhaSXsua.xuatNSX();
				System.out.println("1. Sua Ten");
				System.out.println("2. Sua SDT");
				System.out.println("3. Sua dia chi");
				System.out.println("4. Sua email");
				System.out.println("0. Thoat sua");
				switch (Lib.takeInputChoice(0, 4)) {
					case 1 -> nhaSXsua.settenNSX(Lib.takeStringInput("Nhap ten moi: "));
					case 2 -> nhaSXsua.setsdtNSX(Lib.takeStringInput("Nhap SDT moi: "));
					case 3 -> nhaSXsua.setdiachiNSX(Lib.takeStringInput("Nhap dia chi moi: "));
					case 4 -> nhaSXsua.setemailNSX(Lib.takeStringInput("Nhap email moi: "));
					case 0 -> outChange = true;

				}
				if (!outChange)
					Lib.clearScreen();
			} while (!outChange);
		}
	}

	public void menu() {
		while (true) {
			xuatDS();
			System.out.println("1. Xoa NSX");
			System.out.println("2. Them NSX ");
			System.out.println("3. Tim kiem");
			System.out.println("4. Sua");
			System.out.println("0. Thoat");
			boolean out = false;
			switch (Lib.takeInputChoice(0, 4)) {
				case 1 -> xoaNSX();
				case 2 -> themNSX();
				case 3 -> timKiemTrongBang();
				case 4 -> menuSuaNSX();
				case 0 -> out = true;
			}
			if (out)
				break;
			Lib.clearScreen();
		}

	}

	public void timKiemTrongBang(){
		String tuKhoa = Lib.takeStringInput("Nhap tu khoa: ");
		NhaSX []filter = new NhaSX[getSoLuong()];
		int length = 0;
		for (int i = 0; i < getSoLuong(); i++) {
			if(
					nsxArray[i].gettenNSX().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					nsxArray[i].getdiachiNSX().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					nsxArray[i].getsdtNSX().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT)) ||
					nsxArray[i].getemailNSX().toLowerCase(Locale.ROOT).contains(tuKhoa.toLowerCase(Locale.ROOT))
			)
			{
				filter[length++] = nsxArray[i];
			}
		}

		System.out.println(Lib.toBlueText("Tim kiem trong bang theo tu khoa: ")  + Lib.toGreenText(tuKhoa));
		if(length == 0)
		{
			Lib.printError("Khong tim thay");
			return;
		}
		xuatTieuDe();
		for (int i = 0; i < length; i++) {
			filter[i].xuatNSX();
		}
	}




	//Getter and Setter
	public void setSLuong(int SoLuong) {
		nsxArray = Arrays.copyOf(nsxArray, SoLuong);
	}
	public int getSoLuong() {
		return nsxArray.length;
	}
	public NhaSX[] getNsxArray() {
		return nsxArray;
	}

	public void setNsxArray(NhaSX[] nsxArray) {
		this.nsxArray = nsxArray;
	}
}
