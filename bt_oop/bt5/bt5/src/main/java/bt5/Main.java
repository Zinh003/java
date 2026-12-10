package bt5;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee("Vinh", 6_000_000L);
        SalesEmployee sales1 = new SalesEmployee("Thang", 6_000_000L, 10);
        SalesEmployee sales2 = new SalesEmployee("Lan", 6_000_000L, 8);

        System.out.println("Luong Employee: " + emp.monthlyPay());
        System.out.println("Luong SalesEmployee (10 don hang): " + sales1.monthlyPay());
        System.out.println("Luong SalesEmployee (8 don hang): " + sales2.monthlyPay());
    }
}