package Restaurant;

import java.util.ArrayList;

public class Restaurant {
  private ArrayList<String> menuItems;
  private ArrayList<Double> prices;
  private ArrayList<Double> ratings;

  public Restaurant() {
    menuItems = new ArrayList<>();
    prices = new ArrayList<>();
    ratings = new ArrayList<>();
  }

  public void addItem(String item, double price, double rating) {
    menuItems.add(item);
    prices.add(price);
    ratings.add(rating);
    System.out.println("Added item: " + item + " | Price: ₱" + price + " | Rating: " + rating);
  }

  public void removeItem(String item) {
    int index = menuItems.indexOf(item);
    if (index != -1) {
      menuItems.remove(index);
      prices.remove(index);
      ratings.remove(index);
      System.out.println("Removed item: " + item);
    } else {
      System.out.println("Item not found: " + item);
    }
  }

  public void calculateAverageRating() {
    if (ratings.isEmpty()) {
      System.out.println("No ratings available.");
      return;
    }

    double sum = 0;
    for (double rating : ratings) {
      sum += rating;
    }

    double average = sum / ratings.size();
    System.out.println("Average Rating: " + String.format("%.2f", average));
  }

  public void displayMenu() {
    System.out.println("\n----- MENU -----");
    for (int i = 0; i < menuItems.size(); i++) {
      System.out.println(menuItems.get(i) + " - ₱" + prices.get(i) + " | Rating: " + ratings.get(i));
    }
    System.out.println("----------------");
  }
}
