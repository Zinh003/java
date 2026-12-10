import java.util.Scanner;

public class Dienthoai extends Phuongthuc {
	protected String maDienThoai;
	protected String tenDienThoai;
	protected String nhaNSX;
	protected int giathanh;
	protected String heDieuHanh;
	
	
	public Dienthoai() {
		
	}
	public Dienthoai(String maDienThoai, String tenDienThoai, String nhaNSX, int giathanh, String heDieuHanh)
			 {
		
		this.maDienThoai = maDienThoai;
		this.tenDienThoai = tenDienThoai;
		this.nhaNSX = nhaNSX;
		this.giathanh = giathanh;
		this.heDieuHanh = heDieuHanh;
		
	}
	public String getMaDienThoai() {
		return maDienThoai;
	}
	public void setMaDienThoai(String maDienThoai) {
		this.maDienThoai = maDienThoai;
	}
	public String getTenDienThoai() {
		return tenDienThoai;
	}
	public void setTenDienThoai(String tenDienThoai) {
		this.tenDienThoai = tenDienThoai;
	}
	public String getNhaNSX() {
		return nhaNSX;
	}
	public void setNhaNSX(String nhaNSX) {
		this.nhaNSX = nhaNSX;
	}
	public int getGiathanh() {
		return giathanh;
	}
	public void setGiathanh(int giathanh) {
		this.giathanh = giathanh;
	}
	public String getHeDieuHanh() {
		return heDieuHanh;
	}
	public void setHeDieuHanh(String heDieuHanh) {
		this.heDieuHanh = heDieuHanh;
	}
	
	public void nhap()
	{
		System.out.println("Nhap ma dien thoai : ");
		Scanner sc=new Scanner(System.in);
		maDienThoai=sc.nextLine();
		System.out.println("Nhap ten dien thoai : ");
		Scanner st=new Scanner(System.in);
		tenDienThoai=st.nextLine();
		Scanner se=new Scanner(System.in);
		System.out.println("Nhap gia thanh dien thoai : ");
		giathanh=Integer.parseInt(se.nextLine());
		
	
	}
	@Override
	public String toString() {
		return "Dienthoai [maDienThoai=" + maDienThoai + ", tenDienThoai=" + tenDienThoai + ", nhaNSX=" + nhaNSX
				+ ", giathanh=" + giathanh + ", heDieuHanh=" + heDieuHanh + "]";
	}
	public void xuat() {
		System.out.printf("%-20s|%-20s|-%20s|-%10d|-%20s",maDienThoai,tenDienThoai,nhaNSX,giathanh,heDieuHanh);
		System.out.println("Ma dien thoai la : "+maDienThoai);
		System.out.println("Ten dien thoai la : "+tenDienThoai);
		System.out.println("Nha san xuat la : "+nhaNSX);
		System.out.println("Gia thanh la : "+giathanh);
		System.out.println("He dieu hanh la :"+heDieuHanh);
		
	}
	
}
