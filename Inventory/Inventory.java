package Inventory;

import java.util.ArrayList;

class Product {
  private String name;
  private int quantity;

  public Product(String name, int quantity) {
    this.name = name;
    this.quantity = quantity;
  }

  public String toString() {
    return "ProductName: " + name + " / ProductQuantity: " + quantity;
  }

  public String getName() {
    return name;
  }

  public int getQuantity() {
    return quantity;
  }
}

public class Inventory {
  private ArrayList<Product> products;

  public Inventory() {
    this.products = new ArrayList<>();
  }

  public void addProduct(Product product) {
    products.add(product);
    System.out.println("Successfully added the product: " + product + " to the inventory");
  }

  public void removeProduct(String name) {
    for (Product p : products) {
      if (p.getName().equals(name)) {
        products.remove(p);
        System.out.println("Removed the product: " + p.getName());
        return;
      }
    }
    System.out.println("No product name such exist!");
  }

  public void checkLowInventory(int quantityToCompare) {
    boolean hasLowStock = false;

    for (Product p : products) {
      if (p.getQuantity() < quantityToCompare) {
        System.out.println("- " + p.getName() + " (Quantity: " + p.getQuantity() + ")");
        hasLowStock = true;
      }
    }

    if (!hasLowStock) {
      System.out.println("All products have sufficient stock.");
    }
  }

  public void displayInventory() {
    if (products.isEmpty()) {
      System.out.println("Inventory is empty.");
    } else {
      System.out.println("\nCurrent Inventory:");
      for (Product p : products) {
        System.out.println("- " + p.getName() + " (Quantity: " + p.getQuantity() + ")");
      }
    }
  }
}