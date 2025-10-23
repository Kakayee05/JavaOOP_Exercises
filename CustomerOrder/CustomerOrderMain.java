package CustomerOrder;

public class CustomerOrderMain {
  public static void main(String[] args) {
    OnlineOrder order = new OnlineOrder("ORD12345", "John Doe", "2025-10-24", "Cebu City, Visayas", "TRK987654");

    System.out.println("=== Online Order Details ===");
    order.displayOrderDetails();

    System.out.println("\n=== Updating Tracking Status ===");
    order.updateTrackingStatus("Shipped");
    order.updateTrackingStatus("Out for Delivery");
    order.updateTrackingStatus("Delivered");

    System.out.println("\n=== Final Order Details ===");
    order.displayOrderDetails();
  }
}
