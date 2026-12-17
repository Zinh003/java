package baithi;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Part 2a: Create, input, and display a single Computer object
        System.out.println("=== PART A: SINGLE COMPUTER ===");
        Computer singleComputer = inputComputer(scanner);
        System.out.println("\n--- Single Computer Information ---");
        singleComputer.displayInfo();

        // Part 2b: Create, input, and display an ArrayList of Computer objects
        System.out.println("\n=== PART B: MULTIPLE COMPUTERS ===");
        ArrayList<Computer> computerList = new ArrayList<>();

        int count = 0;
        while (true) {
            try {
                System.out.print("Enter the number of computers to add: ");
                count = Integer.parseInt(scanner.nextLine());
                if (count > 0) {
                    break;
                }
                System.out.println("Please enter a number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details for Computer #" + (i + 1) + ":");
            Computer comp = inputComputer(scanner);
            computerList.add(comp);
        }

        System.out.println("\n--- All Computers in the List ---");
        for (Computer comp : computerList) {
            comp.displayInfo();
        }

        scanner.close();
    }

    // Helper method to read and validate input for one Computer using setters
    private static Computer inputComputer(Scanner scanner) {
        Computer comp = new Computer();

        while (true) {
            try {
                System.out.print("Enter Number (ID): ");
                int id = Integer.parseInt(scanner.nextLine());
                if (comp.setId(id)) {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }

        while (true) {
            System.out.print("Enter Manufacturer: ");
            String manufacturer = scanner.nextLine();
            if (comp.setManufacturer(manufacturer)) {
                break;
            }
        }

        while (true) {
            try {
                System.out.print("Enter Year of manufacture: ");
                int year = Integer.parseInt(scanner.nextLine());
                if (comp.setYear(year)) {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid year.");
            }
        }

        while (true) {
            try {
                System.out.print("Enter Price: ");
                double price = Double.parseDouble(scanner.nextLine());
                if (comp.setPrice(price)) {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        return comp;
    }
}