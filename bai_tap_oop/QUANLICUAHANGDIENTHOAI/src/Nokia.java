import java.util.Scanner;

public class Nokia extends Dienthoai {

	protected int socamera;

	public Nokia() {
		socamera=socamera;
		nhaNSX="Nokia";
		// TODO Auto-generated constructor stub
	}

	

	public Nokia(int socamera) {
		nhaNSX="Nokia";
		this.socamera = socamera;
	}

	public Nokia(String maDienThoai, String tenDienThoai, String nhaNSX, int giathanh, String heDieuHanh,int socamera) {
		super(maDienThoai, tenDienThoai, nhaNSX, giathanh, heDieuHanh);
		// TODO Auto-generated constructor stub
		this.socamera = socamera;
		nhaNSX="Nokia";
		
	}



	public int getSocamera() {
		return socamera;
	}

	public void setSocamera(int socamera) {
		this.socamera = socamera;
	}

	@Override
	public String getMaDienThoai() {
		// TODO Auto-generated method stub
		return super.getMaDienThoai();
	}

	@Override
	public void setMaDienThoai(String maDienThoai) {
		// TODO Auto-generated method stub
		super.setMaDienThoai(maDienThoai);
	}

	@Override
	public String getTenDienThoai() {
		// TODO Auto-generated method stub
		return super.getTenDienThoai();
	}

	@Override
	public void setTenDienThoai(String tenDienThoai) {
		// TODO Auto-generated method stub
		super.setTenDienThoai(tenDienThoai);
	}

	@Override
	public String getNhaNSX() {
		// TODO Auto-generated method stub
		return super.getNhaNSX();
	}

	@Override
	public void setNhaNSX(String nhaNSX) {
		// TODO Auto-generated method stub
		super.setNhaNSX(nhaNSX);
	}

	@Override
	public int getGiathanh() {
		// TODO Auto-generated method stub
		return super.getGiathanh();
	}

	@Override
	public void setGiathanh(int giathanh) {
		// TODO Auto-generated method stub
		super.setGiathanh(giathanh);
	}

	@Override
	public String getHeDieuHanh() {
		// TODO Auto-generated method stub
		return super.getHeDieuHanh();
	}

	@Override
	public void setHeDieuHanh(String heDieuHanh) {
		// TODO Auto-generated method stub
		super.setHeDieuHanh(heDieuHanh);
	}



	@Override
	public void nhap() {
		// TODO Auto-generated method stub
		super.nhap();
		heDieuHanh="Nokia";
		nhaNSX="Nokia";
		System.out.println("Nhap so camera cua dien thoai : ");
		Scanner scanner=new Scanner(System.in);
		socamera=Integer.parseInt(scanner.nextLine());
		
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

	@Override
	public void xuat() {
		// TODO Auto-generated method stub
	
		System.out.printf("\n%20s|%20s|%20s|%10d|%20s|%20d|",maDienThoai,tenDienThoai,nhaNSX,giathanh,heDieuHanh,socamera);
		
	}
	public void sua()
	{
		System.out.println("Nhap ten dien thoai : ");
		Scanner st=new Scanner(System.in);
		tenDienThoai=st.nextLine();
		Scanner se=new Scanner(System.in);
		System.out.println("Nhap gia thanh dien thoai : ");
		giathanh=Integer.parseInt(se.nextLine());
		heDieuHanh="Nokia";
		nhaNSX="Nokia";
		System.out.println("Nhap so camera cua dien thoai : ");
		Scanner scanner=new Scanner(System.in);
		socamera=Integer.parseInt(scanner.nextLine());
	}
 
}
