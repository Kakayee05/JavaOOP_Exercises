package Vehicle;

public class VehicleMain {
  public static void main(String[] args) {
    Car car = new Car("Toyota", "Camry", 2022, 15.1);
    Truck truck = new Truck("Ford", "Ranger", 2023, 1200.0);

    car.displayDetails();
    truck.displayDetails();
  } 
}
