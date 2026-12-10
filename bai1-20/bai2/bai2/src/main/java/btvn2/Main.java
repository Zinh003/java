package btvn2;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        double length = sc.nextDouble();
        double width = sc.nextDouble();

        System.out.printf(Locale.US, "Chu vi: %.2f%n", tinhChuVi(length, width));
        System.out.printf(Locale.US, "Dien tich: %.2f%n", tinhDienTich(length, width));
    }

    static double tinhChuVi(double a, double b) {
        return (a + b) * 2;
    }

    static double tinhDienTich(double a, double b) {
        return a * b;
    }
}