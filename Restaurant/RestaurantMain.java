package Restaurant;

public class RestaurantMain {
  public static void main(String[] args) {
    Restaurant restaurant = new Restaurant();

    restaurant.addItem("Burger", 120.0, 4.5);
    restaurant.addItem("Fries", 60.0, 4.0);
    restaurant.addItem("Spaghetti", 90.0, 4.8);

    restaurant.displayMenu();

    restaurant.calculateAverageRating();

    restaurant.removeItem("Fries");
    restaurant.displayMenu();
  }
}
