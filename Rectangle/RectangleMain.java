package Rectangle;
public class RectangleMain {
  public static void main(String[] args) {
    Rectangle rec1 = new Rectangle(10.10, 20.3);

    rec1.calculateArea();
    rec1.calculatePerimeter();

    rec1.printDetails();
  }
}
