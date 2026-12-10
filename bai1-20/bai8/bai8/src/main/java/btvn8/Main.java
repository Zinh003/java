package btvn8;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("So chu so: " + demChuSo(n));
    }

    static int demChuSo(int number) {
        int count = 1;
        while (number <= -10 || number >= 10) {
            number /= 10;
            count++;
        }
        return count;
    }
}