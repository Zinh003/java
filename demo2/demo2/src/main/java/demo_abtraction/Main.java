package demo_abtraction;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demo Abstraction");
        Shape rectangle = new Rectangle(5, 3);
        Shape square = new Square(4);

        System.out.println("Hinh chu nhat - Dien tich: " + rectangle.area() + ", Chu vi: " + rectangle.perimeter());
        System.out.println("Hinh vuong - Dien tich: " + square.area() + ", Chu vi: " + square.perimeter());
    }
}