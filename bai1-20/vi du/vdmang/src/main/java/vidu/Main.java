package vidu;

// public class Main {
//     public static void main(String[] args) {
//         System.out.println("Vi du ve mang");
//         int[] sothuc = new int [10];
//         sothuc[0] = 5; 
//         sothuc[1] = 10;
//         sothuc[2] = 15;
//         sothuc[3] = 20;
//         sothuc[4] = 25;
//         sothuc[5] = 30;
//         sothuc[6] = 35;
//         sothuc[7] = 40;
//         sothuc[8] = 45;
//         sothuc[9] = 50;
//         for (int i = 0; i < sothuc.length; i++) {
//             System.out.println("Gia tri cua phan tu thu " + i + " la: " + sothuc[i]);
//         }
//     }
// }
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khai báo mảng số nguyên gồm 10 phần tử
        int[] arr = new int[10];

        // 1. Nhập 10 số nguyên từ bàn phím và lưu vào mảng
        System.out.println("Nhap 10 so nguyen:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Phan tu thu " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        // 2. Hiển thị 10 số đã nhập ra màn hình
        System.out.print("Cac so da nhap: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(); // Xuống dòng

        // 3. Tính tổng giá trị các số trong mảng
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("Tong cac so trong mang: " + sum);

        scanner.close();
    }
}