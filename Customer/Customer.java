package Customer;

import java.util.ArrayList;

public class Customer {
    protected String name;
    protected String email;
    protected ArrayList<Double> purchaseHistory;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.purchaseHistory = new ArrayList<>();
    }

    public void addPurchase(double amount) {
        if (amount > 0) {
            purchaseHistory.add(amount);
            System.out.println(name + " purchased ₱" + amount);
        } else {
            System.out.println("Invalid purchase amount.");
        }
    }

    public double calculateTotalExpenditure() {
        double total = 0;
        for (double purchase : purchaseHistory) {
            total += purchase;
        }
        return total;
    }

    public void displayInfo() {
        System.out.println("\n--- Customer Information ---");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Total Expenditure: ₱" + String.format("%.2f", calculateTotalExpenditure()));
    }
}
