package btvn7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Tong: " + tinhTong(n));
    }

    static long tinhTong(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++)
            sum += i;
        return sum;
    }
}