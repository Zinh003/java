package demoPayment;

public class CardPayment extends Payment {
    @Override
    public void pay(int amount) {
        System.out.println("Thu tien qua the (tinh them phi 2%): " + (amount * 1.02) + "vnd");
    }

}
