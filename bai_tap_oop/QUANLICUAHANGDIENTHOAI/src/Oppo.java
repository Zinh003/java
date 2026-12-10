import java.util.Scanner;

public class Oppo extends Dienthoai {

	protected float dungluongpin;
	public Oppo() {
		nhaNSX="Oppo";
		dungluongpin=1000;
		// TODO Auto-generated constructor stub
	}

	
	public Oppo(String maDienThoai, String tenDienThoai, String nhaNSX, int giathanh, String heDieuHanh, float dungluongpin) {
		super(maDienThoai, tenDienThoai, nhaNSX, giathanh, heDieuHanh);
		this.dungluongpin=dungluongpin;
		nhaNSX="Oppo";
	}

	public float getDungluongpin() {
		return dungluongpin;
	}

	public void setDungluongpin(float dungluongpin) {
		this.dungluongpin = dungluongpin;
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
		heDieuHanh="Oppo";
		nhaNSX="Oppo";
		System.out.println("Nhap dung luong pin : ");
		Scanner scanner=new Scanner(System.in);
		dungluongpin=scanner.nextFloat();
		
	}


	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}


	@Override
	public void xuat() {
		// TODO Auto-generated method stub
	
		System.out.printf("\n%20s|%20s|%20s|%10d|%20s|%20f|",maDienThoai,tenDienThoai,nhaNSX,giathanh,heDieuHanh,dungluongpin);
	}
	public void sua()
	{
		System.out.println("Nhap ten dien thoai : ");
		Scanner st=new Scanner(System.in);
		tenDienThoai=st.nextLine();
		Scanner se=new Scanner(System.in);
		System.out.println("Nhap gia thanh dien thoai : ");
		giathanh=Integer.parseInt(se.nextLine());
		heDieuHanh="Oppo";
		nhaNSX="Oppo";
		System.out.println("Nhap dung luong pin : ");
		Scanner scanner=new Scanner(System.in);
		dungluongpin=scanner.nextFloat();
	}
	
}
