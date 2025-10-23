package Vehicle;

public class Car extends Vehicle {
  private double trunkSize; 

  public Car(String make, String model, int year, double trunkSize) {
    super(make, model, year);
    this.trunkSize = trunkSize;
  }

  @Override
  public void displayDetails() {
    System.out.println("\n--- Car Details ---");
    super.displayDetails();
    System.out.println("Trunk Size: " + trunkSize + " cubic feet");
  }
}
