package baimoi;

public class Tron implements ITron {
    @Override
    public double calculateArea(double banKinh) {
        return Math.PI * banKinh * banKinh;
    }
    @Override
    public double calculatePerimeter(double banKinh) {
        return 2 * Math.PI * banKinh;
    }
}