package btvn;

public class Main {
    public static void main(String[] args) {
        Wallet w = new Wallet();
        System.out.println(w.topUp(200000));
        System.out.println(w.pay(80000));
        System.out.println(w.pay(150000));
        System.out.println(w.topUp(0));
        System.out.println(w.topUp(400000));
        System.out.println(w.getBalance());
    }
}