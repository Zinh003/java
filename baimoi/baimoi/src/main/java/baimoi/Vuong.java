package baimoi;

public class Vuong implements IVuong {
    @Override
    public double calculateArea(double sideLength) {
        return sideLength * sideLength;
    }
    @Override
    public double calculatePerimeter(double sideLength) {
        return 4 * sideLength;
    }
}