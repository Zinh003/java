package baimoi;

public class Thang implements IThang {
    @Override
    public double calculateArea(double dayLon, double dayNho, double chieuCao) {
        return ((dayLon + dayNho) * chieuCao) / 2;
    }
    @Override
    public double calculatePerimeter(double dayLon, double dayNho, double canhBen1, 
double canhBen2) {
        return dayLon + dayNho + canhBen1 + canhBen2;
    }
}