package demoPayment;

public class Main {
    public static void main(String[] args) {
        Payment[] bill = {
                new CashPayment(),
                new CardPayment(),
                new Momopayment()
        };
        for (Payment p : bill) {
            p.pay(100000);
        }
    }
}