package btvn1;

public class Main {
    public static void main(String[] args) {
        inThongTin("vinh", 23, true);
    }

    static void inThongTin(String name, int age, boolean isStudying) {
        System.out.println("Ho ten: " + name);
        System.out.println("Tuoi: " + age);
        System.out.println("Dang hoc: " + isStudying);
    }
}