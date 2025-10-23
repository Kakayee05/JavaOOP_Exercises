package Customer;

public class LoyalCustomer extends Customer {
  private double discountRate;

  public LoyalCustomer(String name, String email, double discountRate) {
    super(name, email);
    this.discountRate = discountRate;
  }

  public void applyDiscount() {
    double total = calculateTotalExpenditure();
    double discount = total * (discountRate / 100);
    double discountedTotal = total - discount;

    System.out.println("\nLoyal Customer Discount Applied (" + discountRate + "%)");
    System.out.println("Original Total: ₱" + String.format("%.2f", total));
    System.out.println("Discount: ₱" + String.format("%.2f", discount));
    System.out.println("Total After Discount: ₱" + String.format("%.2f", discountedTotal));
  }

  @Override
  public void displayInfo() {
    super.displayInfo();
    System.out.println("Discount Rate: " + discountRate + "%");
  }
}