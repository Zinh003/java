package btvn6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();
        System.out.println(layTenThu(day));
    }

    static String layTenThu(int day) {
        switch (day) {
            case 2:
                return "Thu Hai";
            case 3:
                return "Thu Ba";
            case 4:
                return "Thu Tu";
            case 5:
                return "Thu Nam";
            case 6:
                return "Thu Sau";
            case 7:
                return "Thu Bay";
            case 8:
                return "Chu nhat";
            default:
                return "Ngay khong hop le";
        }
    }
}