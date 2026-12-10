package bt5;

public class SalesEmployee extends Employee {
    private int orderCount;

    public SalesEmployee(String name, long baseSalary, int orderCount) {
        super(name, baseSalary);
        this.orderCount = orderCount;
    }

    @Override
    public long monthlyPay() {
        return super.monthlyPay() + 50_000L * orderCount;
    }
}
