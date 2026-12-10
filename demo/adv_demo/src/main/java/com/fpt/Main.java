package com.fpt;

public class Main {
    public static void main(String[] args) {
        System.out.println("bai tap1: tinh chu vi va dien tich hinh vuong");
        Square square = new Square(5);
        System.out.println("dien tich hinh vuong: " + square.area());
        System.out.println("chu vi hinh vuong: " + square.perimeter());

        System.out.println("bai tap2: tinh chu vi va dien tich hinh tron");
        Circle circle = new Circle(3);
        System.out.println("dien tich hinh tron: " + circle.area());
        System.out.println("chu vi hinh tron: " + circle.perimeter());

        System.out.println("bai tap3: tinh chu vi va dien tich hinh chu nhat");
        Rectangle rectangle = new Rectangle(4, 6);
        System.out.println("dien tich hinh chu nhat: " + rectangle.area());
        System.out.println("chu vi hinh chu nhat: " + rectangle.perimeter());
        
        System.out.println("bai tap4: tinh chu vi va dien tich tam giac");
        Triangle triangle = new Triangle(3, 4, 5);
        System.out.println("dien tich tam giac: " + triangle.area());
        System.out.println("chu vi tam giac: " + triangle.perimeter());

        System.out.println("bai tap5: tinh chu vi va dien tich hinh thang");
        Trapezoid trapezoid = new Trapezoid(8, 4, 3);
        System.out.println("dien tich hinh thang: " + trapezoid.area());
        System.out.println("chu vi hinh thang: " + trapezoid.perimeter());
    }
}