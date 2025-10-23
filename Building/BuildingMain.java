package Building;

public class BuildingMain {
  public static void main(String[] args) {
    System.out.println("=== Residential Building Details ===");
    ResidentialBuilding rb = new ResidentialBuilding("123 Elm Street", 5, 1500.0, 10, 12000.0);
    rb.displayInfo();

    System.out.println("\n=== Commercial Building Details ===");
    CommercialBuilding cb = new CommercialBuilding("456 Oak Avenue", 10, 5000.0, 3000.0, 250.0);
    cb.displayInfo();
  }
}
