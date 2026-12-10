package btvn11;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minutes = sc.nextInt();
        System.out.println(TinhTienGuiXe(minutes));
    }
    static int TinhTienGuiXe(int minutes) {
        int hours = (minutes + 59) / 60;
        int money = (hours <= 2) ? (hours * 5000) : (10000 + (hours - 2) * 3000);
        return Math.min(money, 30000);
    }
    
}