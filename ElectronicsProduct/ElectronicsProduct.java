package ElectronicsProduct;

public class ElectronicsProduct {
  private String productID;
  private String name;
  private double price;

    public ElectronicsProduct(String productID, String name, double price) {
      this.productID = productID;
      this.name = name;
      this.price = price;
  }

  public void applyDiscount(double percentage) {
      if (percentage > 0 && percentage <= 100) {
          double discountAmount = price * (percentage / 100);
          price -= discountAmount;
          System.out.println("Discount of " + percentage + "% applied. Discount amount: ₱" + discountAmount);
      } else {
          System.out.println("Invalid discount percentage!");
      }
  }

  public double calculateFinalPrice() {
      return price;
  }

  public void displayInfo() {
      System.out.println("Product ID: " + productID);
      System.out.println("Name: " + name);
      System.out.println("Price: ₱" + price);
  }
}
