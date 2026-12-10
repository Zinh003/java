package baimoi;

public class TamGiac implements ITamGiac {
    @Override
    public double calculateArea(double a, double b, double c) {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double calculatePerimeter(double a, double b, double c) {
        return a + b + c;
    }
}