package btvn4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(laSoChan(n) ? "So chan" : "So le");
    }

    static boolean laSoChan(int n) {
        return n % 2 == 0;
    }
}