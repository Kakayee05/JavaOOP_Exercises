package Circle;
public class CircleMain {
  public static void main(String[] args) {
    Circle circle1 = new Circle( 5.0);

    System.out.println("Circle Radius: " + circle1.getRadius());

    circle1.setRadius(12.5);
    System.out.println("New Circle Radius: " + circle1.getRadius());
    circle1.printDetails();
    

    

  }
}
