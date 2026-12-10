package com.fpt;

public class Trapezoid implements ITrapezoid, IShape {
    private double a;
    private double b;
    private double h;

    public Trapezoid(double a, double b, double h) {
        this.a = a;
        this.b = b;
        this.h = h;
    }

    @Override
    public double area() {
        return (a + b) * h / 2;
    }

    @Override
    public double perimeter() {
        return a + b + 2 * Math.sqrt(Math.pow((b - a) / 2, 2) + Math.pow(h, 2));
    }


}
