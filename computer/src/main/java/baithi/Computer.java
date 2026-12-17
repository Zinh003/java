package baithi;

public class Computer {
    private int id;
    private String manufacturer;
    private int year;
    private double price;

    // Default constructor with valid initial values
    public Computer() {
        this.id = 1;
        this.manufacturer = "Unknown";
        this.year = 2020;
        this.price = 0.0;
    }

    // Parameterized constructor with validation via setters
    public Computer(int id, String manufacturer, int year, double price) {
        this();
        setId(id);
        setManufacturer(manufacturer);
        setYear(year);
        setPrice(price);
    }

    // Getter and Setter for id
    public int getId() {
        return id;
    }

    public boolean setId(int id) {
        if (id > 0) {
            this.id = id;
            return true;
        }
        System.out.println("Error: Number (ID) must be greater than 0.");
        return false;
    }

    // Getter and Setter for manufacturer
    public String getManufacturer() {
        return manufacturer;
    }

    public boolean setManufacturer(String manufacturer) {
        if (manufacturer != null && !manufacturer.trim().isEmpty()) {
            this.manufacturer = manufacturer.trim();
            return true;
        }
        System.out.println("Error: Manufacturer cannot be empty.");
        return false;
    }

    // Getter and Setter for year
    public int getYear() {
        return year;
    }

    public boolean setYear(int year) {
        if (year > 0) {
            this.year = year;
            return true;
        }
        System.out.println("Error: Year of manufacture cannot be negative or zero.");
        return false;
    }

    // Getter and Setter for price
    public double getPrice() {
        return price;
    }

    public boolean setPrice(double price) {
        if (price >= 0) {
            this.price = price;
            return true;
        }
        System.out.println("Error: Price cannot be negative.");
        return false;
    }

    // Display computer information
    public void displayInfo() {
        System.out.printf("Model Number (ID): %-5d | Manufacturer: %-15s | Year: %-6d | Price: $%.2f%n",
                id, manufacturer, year, price);
    }
}