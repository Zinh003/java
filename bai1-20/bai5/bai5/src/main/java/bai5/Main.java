package bai5;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        double score = sc.nextDouble();
        System.out.println(xeploai(score));

    }

    static String xeploai(double score) {
        if (score < 0 || score > 10)
            return "Điểm không hợp lệ";
        if (score >= 8)
            return "Giỏi";
        if (score >= 6)
            return "Khá";
        if (score >= 5)
            return "Trung Bình";
        return "Yếu";

    }
}
