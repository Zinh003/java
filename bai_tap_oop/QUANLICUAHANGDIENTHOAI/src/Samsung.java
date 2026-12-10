import java.util.Scanner;

public class Samsung extends Dienthoai {
	protected float bonho;
	public Samsung() {
		nhaNSX="Samsung";
		// TODO Auto-generated constructor stub
	}

	public Samsung(String maDienThoai, String tenDienThoai, String nhaNSX, int giathanh, String heDieuHanh,
			float bonho) {
		nhaNSX="Samsung";
	this.bonho=bonho;
	}

	@Override
	public String getMaDienThoai() {
		// TODO Auto-generated method stub
		return super.getMaDienThoai();
	}

	public float getBonho() {
		return bonho;
	}

	public void setBonho(float bonho) {
		this.bonho = bonho;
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
		heDieuHanh="Samsung";
		nhaNSX="Samsung";
		System.out.println("Nhap vao dung luong bo nho : ");
		Scanner scanner=new Scanner(System.in);
		bonho=scanner.nextFloat();
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

	@Override
	public void xuat() {
		// TODO Auto-generated method stub
		

		System.out.printf("\n%20s|%20s|%20s|%10d|%20s|%20f",maDienThoai,tenDienThoai,nhaNSX,giathanh,heDieuHanh,bonho);
		
	}
	public void sua()
	{
		System.out.println("Nhap ten dien thoai : ");
		Scanner st=new Scanner(System.in);
		tenDienThoai=st.nextLine();
		Scanner se=new Scanner(System.in);
		System.out.println("Nhap gia thanh dien thoai : ");
		giathanh=Integer.parseInt(se.nextLine());
		heDieuHanh="Samsung";
		nhaNSX="Samsung";
		System.out.println("Nhap vao dung luong bo nho : ");
		Scanner scanner=new Scanner(System.in);
		bonho=scanner.nextFloat();
	}
	
}
