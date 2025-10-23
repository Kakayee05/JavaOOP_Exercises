package CustomerOrder;

public class OnlineOrder extends CustomerOrder {
  private String deliveryAddress;
  private String trackingNumber;
  private String trackingStatus;

  public OnlineOrder(String orderID, String customer, String orderDate, String deliveryAddress, String trackingNumber) {
      super(orderID, customer, orderDate);
      this.deliveryAddress = deliveryAddress;
      this.trackingNumber = trackingNumber;
      this.trackingStatus = "Processing";
  }

  public int calculateDeliveryTime() {
      if (deliveryAddress.toLowerCase().contains("manila")) {
          return 2;
      } else if (deliveryAddress.toLowerCase().contains("luzon")) {
          return 3;
      } else if (deliveryAddress.toLowerCase().contains("visayas")) {
          return 5;
      } else if (deliveryAddress.toLowerCase().contains("mindanao")) {
          return 7;
      } else {
          return 10;
      }
  }

  public void updateTrackingStatus(String newStatus) {
      this.trackingStatus = newStatus;
      System.out.println("Tracking status updated to: " + trackingStatus);
  }

  @Override
  public void displayOrderDetails() {
      super.displayOrderDetails();
      System.out.println("Delivery Address: " + deliveryAddress);
      System.out.println("Tracking Number: " + trackingNumber);
      System.out.println("Tracking Status: " + trackingStatus);
      System.out.println("Estimated Delivery Time: " + calculateDeliveryTime() + " days");
  }
}
