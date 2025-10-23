package Rectangle;
public class Rectangle {
  private double width;
  private double height;

  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  public double calculateArea() {
    return width * height;
  }

  public double calculatePerimeter() {
    return 2 * (width * height);
  }

  public void printDetails() {
    System.out.println("--- Rectangle Details ---");
    System.out.println("Dimensions: " + this.width + " x " + this.height);
    System.out.println("Area: " + calculateArea());
    System.out.println("Perimeter: " + calculatePerimeter());
  }
}
