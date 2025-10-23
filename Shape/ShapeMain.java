package Shape;

public class ShapeMain {
  public static void main(String[] args) {
    Shape rectangle = new Rectangle(5, 3);
    Shape circle = new Circle(4);
    Shape triangle = new Triangle(3, 4, 5);

    System.out.println("Rectangle Area: " + rectangle.calculateArea());
    System.out.println("Rectangle Perimeter: " + rectangle.calculatePerimeter());

    System.out.println("\nCircle Area: " + circle.calculateArea());
    System.out.println("Circle Perimeter: " + circle.calculatePerimeter());

    System.out.println("\nTriangle Area: " + triangle.calculateArea());
    System.out.println("Triangle Perimeter: " + triangle.calculatePerimeter());
  }
}
