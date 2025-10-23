package Customer;

public class CustomerMain {
  public static void main(String[] args) {
    LoyalCustomer customer = new LoyalCustomer("Kyle Alba", "kyle@example.com", 10.0);

    customer.addPurchase(1500.0);
    customer.addPurchase(2500.0);
    customer.addPurchase(1000.0);

    customer.displayInfo();
    customer.applyDiscount();
  }
}
