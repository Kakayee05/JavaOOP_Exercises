package ElectronicsProduct;

public class WashingMachine extends ElectronicsProduct {
  private int warrantyPeriod; 

  public WashingMachine(String productID, String name, double price, int warrantyPeriod) {
    super(productID, name, price);
    this.warrantyPeriod = warrantyPeriod;
  }

  public void extendWarranty(int extraYears) {
    if (extraYears > 0) {
      warrantyPeriod += extraYears;
      System.out
          .println("Warranty extended by " + extraYears + " year(s). Total warranty: " + warrantyPeriod + " years.");
    } else {
      System.out.println("Invalid extension period!");
    }
  }

  @Override
  public void displayInfo() {
    super.displayInfo();
    System.out.println("Warranty Period: " + warrantyPeriod + " years");
  }
}