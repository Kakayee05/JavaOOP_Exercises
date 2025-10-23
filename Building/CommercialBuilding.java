package Building;

public class CommercialBuilding extends Building {
  private double officeSpace;
  private double rentPerSquareMeter;

  public CommercialBuilding(String address, int numberOfFloors, double totalArea, double officeSpace,
      double rentPerSquareMeter) {
    super(address, numberOfFloors, totalArea);
    this.officeSpace = officeSpace;
    this.rentPerSquareMeter = rentPerSquareMeter;
  }

  public double calculateTotalRent() {
    return officeSpace * rentPerSquareMeter;
  }

  @Override
  public void displayInfo() {
    super.displayInfo();
    System.out.println("Office Space: " + officeSpace + " sq.m");
    System.out.println("Rent per sq.m: ₱" + rentPerSquareMeter);
    System.out.println("Total Rent: ₱" + calculateTotalRent());
  }
}
