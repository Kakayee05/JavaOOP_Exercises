package ElectronicsProduct;

public class ElectronicsProductMain {
  public static void main(String[] args) {
    WashingMachine wm = new WashingMachine("WM123", "Samsung EcoBubble", 25000.00, 2);

    System.out.println("=== Product Details ===");
    wm.displayInfo();

    System.out.println("\n=== Applying Discount ===");
    wm.applyDiscount(10); 
    System.out.println("\nFinal Price: ₱" + wm.calculateFinalPrice());

    System.out.println("\n=== Extending Warranty ===");
    wm.extendWarranty(1);

    System.out.println("\n=== Updated Product Details ===");
    wm.displayInfo();
  }
}
