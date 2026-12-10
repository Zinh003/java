package demoPayment;

public class CashPayment extends Payment {
    @Override
    public void pay(int amount) {
        System.out.println("Thu tien mat truc tiep: " + amount + "vnd");
    }

}
