package Vehicle;

public class Truck extends Vehicle {
  private double payloadCapacity; 

  public Truck(String make, String model, int year, double payloadCapacity) {
    super(make, model, year);
    this.payloadCapacity = payloadCapacity;
  }

  @Override
  public void displayDetails() {
    System.out.println("\n--- Truck Details ---");
    super.displayDetails();
    System.out.println("Payload Capacity: " + payloadCapacity + " kg");
  }
}
