package baimoi;
public class HinhChuNhat implements IHinhChuNhat {
    @Override
    public double calculateArea(double chieuDai, double chieuRong) {
        return chieuDai * chieuRong;
    }
    @Override
    public double calculatePerimeter(double chieuDai, double chieuRong) {
        return (chieuDai + chieuRong) * 2;
    }
}