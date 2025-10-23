package Circle;
public class Circle {
  private double radius;

  public Circle(double radius) {
    this.radius = radius;
  }

  public double getRadius() {
    return radius;
  }

  public void setRadius(double radius) {
    this.radius = radius;
  }

  public double calculateArea() {
    return Math.PI * radius * radius;
  }

  public double calculateCircumference() {
    return 2 * Math.PI * radius;
  }

  public void printDetails() {
    System.out.println("--- Circle Details ---");
    System.out.printf("Radius: %.2f\n", this.radius);
    System.out.printf("Area: %.2f\n", calculateArea());
    System.out.printf("Circumference: %.2f\n", calculateCircumference());
  }
}
