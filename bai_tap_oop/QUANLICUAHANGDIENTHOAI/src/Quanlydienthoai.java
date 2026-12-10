import java.awt.font.TextHitInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import javax.swing.plaf.basic.BasicViewportUI;

public class Quanlydienthoai extends LoiNhapLieu{
	public  Boolean kiemtra(int s)
	{
		if(s<0||s>=15)
		{
			try {	
			} catch (Exception e) {
				System.out.println(e);
			}
			return false;
		}
		return true;
	}
	public static void main(String[] args) {
		int n;
		Scanner scanner=new Scanner(System.in);
		ArrayList<Nokia> dsNokia=new ArrayList<Nokia>();
		ArrayList<Samsung> dsSamsung=new ArrayList<Samsung>();
		ArrayList<Oppo> dsOppos=new ArrayList<Oppo>();
		System.out.println("Nhap so luong dien thoai =  ");
		n=scanner.nextInt();
		System.out.println("\n=============================================================================");
		System.out.println("Nhap thong tin dien thoai nha san xuat nokia ");
		for(int i=0;i<n;i++)
		{
		Nokia aNokia=new Nokia();
			aNokia.nhap();
			dsNokia.add(aNokia);
		
		}
		System.out.println("\n=============================================================================");
		System.out.println("Nhap thong tin dien thoai nha san xuat sam sung ");
		for(int i=0;i<n;i++)
		{
		Samsung aSamsung=new Samsung();
			aSamsung.nhap();
			dsSamsung.add(aSamsung);
		
		}
		System.out.println("\n=============================================================================");
		System.out.println("Nhap thong tin dien thoai nha san xuat oppo ");
		for(int i=0;i<n;i++)
		{
		Oppo aOppo=new Oppo();
			aOppo.nhap();
			dsOppos.add(aOppo);
		
		}
	System.out.println("\n=============================================================================");
	System.out.println("Thong tin dien thoai Oppo ");
	System.out.printf("%20s|%20s|%20s|%10s|%20s|%20s|","Ma dien thoai","Ten dien thoai","Nha san xuat","Gia thanh","He dieu hanh","Dung luong pin");
	for (Oppo oppo : dsOppos) {
		oppo.xuat();
	}
	System.out.println("\n=============================================================================");
	System.out.println("Thong tin dien thoai Nokia ");
	System.out.printf("%20s|%20s|%20s|%10s|%20s|%20s|","Ma dien thoai","Ten dien thoai","Nha san xuat","Gia thanh","He dieu hanh","So camera");
	for(Nokia nokia:dsNokia)
	{
		nokia.xuat();
	}
	System.out.println("\n=============================================================================");
	System.out.println("Thong tin dien thoai Sam sung ");
	System.out.printf("%20s|%20s|%20s|%10s|%20s|%20s|","Ma dien thoai ","Ten dien thoai","Nha san xuat","Gia thanh","He dieu hanh","Dung luong bo nho");
	for(Samsung samsung:dsSamsung)
	{
		samsung.xuat();
	}
	System.out.println("\n=============================================================================");
	int luachon=1;
	do {
		System.out.println("\n========================MENU===============================\n");
		System.out.println("1.Them thong tin dien thoai nokia ");
		System.out.println("2.Them thong tin dien thoai oppo");
		System.out.println("3.Them thong tin dien thoai sam sung ");
		System.out.println("4.Sua thong tin dien thoai nokia theo ma dien thoai ");
		System.out.println("5.Sua thong tin dien thoai sam sung theo ma dien thoai ");
		System.out.println("6.Sua thong tin dien thoai oppo theo ma dien thoai ");
		System.out.println("7.Xoa thong tin dien thoai nokia theo ma dien thoai ");
		System.out.println("8.Xoa thong tin dien thoai sam sung theo ma dien thoai ");
		System.out.println("9.Xoa thong tin dien thoai oppo theo ma dien thoai ");
		System.out.println("10.In thong tin dien thoai ");
		System.out.println("11.Sap xep thong tin dien thoai nokia theo ten dien thoai theo thu tu tu A den Z");
		System.out.println("12.Sap xep thong tin dien thoai sam sung theo ten dien thoai theo thu tu tu A den Z");
		System.out.println("13.Sap xep thong tin dien thoai oppo theo ten dien thoai theo thu tu tu A den Z");
		System.out.println("14.Thoat");
		System.out.println("Nhap lua chon = ");
		luachon=scanner.nextInt();
		if(luachon==1)
		{
			System.out.println("\n=============================================================================");
			System.out.println("\nThem thong tin dien thoai nokia ");
			Nokia aNokia=new Nokia();
			aNokia.nhap();
			dsNokia.add(aNokia);
		}
		if(luachon==2)
		{
			System.out.println("\n=============================================================================");
			System.out.println("\nThem thong tin dien thoai oppo");
			Oppo aOppo=new Oppo();
			aOppo.nhap();
			dsOppos.add(aOppo);
		}
		if(luachon==3)
		{
			System.out.println("\n=============================================================================");
			System.out.println("\nThem thong tin dien thoai sam sung ");
			Samsung aSamsung=new Samsung();
			aSamsung.nhap();
			dsSamsung.add(aSamsung);
		}
		if(luachon==4)
		{
			System.out.println("\n=============================================================================");
			System.out.println("\nNhap ma dien thoai nokia can sua : ");
			Scanner sdScanner=new Scanner(System.in);
			String maString=sdScanner.nextLine();
			int dem=0;
			for(Nokia aNokia:dsNokia)
			{
				
				if(aNokia.getMaDienThoai().equals(maString)==true &&dem<dsNokia.size())
				{
					
					aNokia.sua();
				dsNokia.set(dem, aNokia);
				}
				dem++;
			}
		}
		if(luachon==5)
		{
			System.out.println("\n=============================================================================");
			System.out.println("\nNhap ma dien thoai sam sung can sua : ");
			Scanner sdScanner=new Scanner(System.in);
			String maString=sdScanner.nextLine();
			int dem=0;
			for(Samsung aSamsung:dsSamsung)
			{
				
				if(aSamsung.getMaDienThoai().equals(maString)==true &&dem<dsSamsung.size())
				{
					aSamsung.sua();
				dsSamsung.set(dem, aSamsung);
				}
				dem++;
			}
		}
		if(luachon==6)
		{
			System.out.println("\n=============================================================================");
			System.out.println("\nNhap ma dien thoai oppo can sua : ");
			Scanner sdScanner=new Scanner(System.in);
			String maString=sdScanner.nextLine();
			int dem=0;
			for(Oppo aOppo:dsOppos)
			{
				
				if(aOppo.getMaDienThoai().equals(maString)==true &&dem<dsOppos.size())
				{
					aOppo.sua();
				dsOppos.set(dem, aOppo);
				}
				dem++;
			}
		}
		if(luachon==7)
		{
			System.out.println("\n=============================================================================");
			System.out.println("\nNhap ma dien thoai nokia can xoa : ");
			Scanner sdScanner=new Scanner(System.in);
			String maString=sdScanner.nextLine();
			int dem=0;
			for(Nokia aNokia:dsNokia)
			{
				
				if(aNokia.getMaDienThoai().equals(maString)==true &&dem<dsNokia.size())
				{
				dsNokia.remove(aNokia);
				}
				dem++;
			}
		}
		if(luachon==8)
		{
			System.out.println("\n=============================================================================");
			System.out.println("Nhap ma dien thoai sam sung can xoa : ");
			Scanner sdScanner=new Scanner(System.in);
			String maString=sdScanner.nextLine();
			int dem=0;
			for(Samsung aSamsung:dsSamsung)
			{
				dem++;
				if(aSamsung.getMaDienThoai().equals(maString)==true &&dem<dsSamsung.size())
				{
				dsSamsung.remove(aSamsung);
				}
				dem++;
			}
		}
		if(luachon==9) {
			System.out.println("\n=============================================================================");
			System.out.println("Nhap ma dien thoai oppo can sua : ");
			Scanner sdScanner=new Scanner(System.in);
			String maString=sdScanner.nextLine();
			int dem=0;
			for(Oppo aOppo:dsOppos)
			{
				dem++;
				if(aOppo.getMaDienThoai().equals(maString)==true &&dem<dsOppos.size())
				{
				dsOppos.remove(aOppo);
				}
				dem++;
			}
		}
		if(luachon==10)
		{
			System.out.println("\n=============================================================================");
			System.out.println("Thong tin dien thoai Oppo ");
			System.out.printf("%20s|%20s|%20s|%10s|%20s|%20s|","Ma dien thoai","Ten dien thoai","Nha san xuat","Gia thanh","He dieu hanh","Dung luong pin");
			for (Oppo oppo : dsOppos) {
				oppo.xuat();
			}
			System.out.println("\n=============================================================================");
			System.out.println("Thong tin dien thoai Nokia ");
			System.out.printf("%20s|%20s|%20s|%10s|%20s|%20s|","Ma dien thoai","Ten dien thoai","Nha san xuat","Gia thanh","He dieu hanh","So camera");
			for(Nokia nokia:dsNokia)
			{
				nokia.xuat();
			}
			System.out.println("\n=============================================================================");
			System.out.println("Thong tin dien thoai Sam sung ");
			System.out.printf("%20s|%20s|%20s|%10s|%20s|%20s|","Ma dien thoai ","Ten dien thoai","Nha san xuat","Gia thanh","He dieu hanh","Dung luong bo nho");
			for(Samsung samsung:dsSamsung)
			{
				samsung.xuat();
			}
			System.out.println("\n=============================================================================");
		}
		if(luachon==11)
		{
			Collections.sort(dsNokia,new Comparator<Nokia>() {
				@Override
				public int compare(Nokia o1, Nokia o2) {
					// TODO Auto-generated method stub
					
					return (o1.getTenDienThoai().compareTo(o2.getTenDienThoai()));
				}
			});
		}
		if(luachon==12)
		{
			Collections.sort(dsSamsung,new Comparator<Samsung>() {
				@Override
				public int compare(Samsung o1, Samsung o2) {
					// TODO Auto-generated method stub
					return (o1.getTenDienThoai().compareTo(o2.getTenDienThoai()));
				}
			});
		}
		if(luachon==13)
		{
			Collections.sort(dsOppos,new Comparator<Oppo>() {
				@Override
				public int compare(Oppo o1, Oppo o2) {
					// TODO Auto-generated method stub
					return (o1.getTenDienThoai().compareTo(o2.getTenDienThoai()));
				}
			});
		}
		if(luachon==14)
		{
			break;
		}
		
	}while(luachon<=15);
	
	}
}
