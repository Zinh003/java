package demoPayment;

public class Momopayment extends Payment {
    @Override
    public void pay(int amount) {
        System.out.println("Quet QR thanh toan: " + amount + "vnd");
    }

}
