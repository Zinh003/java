package bt5;

public class Employee {
    private String name;
    private long baseSalary;

    public Employee(String name, long baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public long monthlyPay() {
        return baseSalary;
    }

    public String getName() {
        return name;
    }
}
