package baimoi;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tinh dien tich va chu vi cac hinh");
        // 1. Hình vuông
        IVuong V = new Vuong();
        double sideLength = 5.0;
        double VArea = V.calculateArea(sideLength);
        double VPerimeter = V.calculatePerimeter(sideLength);
        // 2. Hình chữ nhật
        IHinhChuNhat hcn = new HinhChuNhat();
        double hcnArea = hcn.calculateArea(6, 4);
        double hcnPerimeter = hcn.calculatePerimeter(6, 4);
        // 3. Hình tam giác
        ITamGiac tamGiac = new TamGiac();
        double tgArea = tamGiac.calculateArea(3, 4, 5);
        double tgPerimeter = tamGiac.calculatePerimeter(3, 4, 5);
        // 4. Hình tròn
        ITron tron = new Tron();
        double tronArea = tron.calculateArea(6);
        double tronPerimeter = tron.calculatePerimeter(6);
        // 5. Hình thang
        IThang thang = new Thang();
        double thangArea = thang.calculateArea(8, 4, 3);
        double thangPerimeter = thang.calculatePerimeter(8, 4, 4, 5);
        // In kết quả từng hình
        System.out.println("Hinh vuong: Dien tich = " + VArea + ", Chu vi = " + 
VPerimeter);
        System.out.println("Hinh chu nhat: Dien tich = " + hcnArea + ", Chu vi = " + 
hcnPerimeter);
        System.out.println("Hinh tam giac: Dien tich = " + tgArea + ", Chu vi = " + 
tgPerimeter);
        System.out.println("Hinh tron: Dien tich = " + tronArea + ", Chu vi = " + 
tronPerimeter);
        System.out.println("Hinh thang: Dien tich = " + thangArea + ", Chu vi = " + 
thangPerimeter);
    }
}
