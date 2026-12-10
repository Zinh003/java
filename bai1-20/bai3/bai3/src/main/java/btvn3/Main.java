package btvn3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalSeconds = sc.nextInt();
        doiThoiGian(totalSeconds);
    }

    static void doiThoiGian(int s) {
        int hours = s / 3600;
        int minutes = (s % 3600) / 60;
        int seconds = s % 60;
        System.out.printf("%d gio %d phut %d giay%n", hours, minutes, seconds);
    }
}