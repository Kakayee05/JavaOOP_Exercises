package Inventory;

public class InventoryMain {
  public static void main(String[] args) {
    Inventory inventory = new Inventory();

    Product p1 = new Product("Laptop", 5);
    Product p2 = new Product("Mouse", 2);
    Product p3 = new Product("Keyboard", 8);

    inventory.addProduct(p1);
    inventory.addProduct(p2);
    inventory.addProduct(p3);

    inventory.displayInventory();

    inventory.checkLowInventory(1);

    inventory.removeProduct("Mouse");

    inventory.displayInventory();
  }
}
