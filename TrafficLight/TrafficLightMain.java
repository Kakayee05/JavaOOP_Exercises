package TrafficLight;
public class TrafficLightMain {
  public static void main(String[] args) {
    TrafficLight light = new TrafficLight("Red", 30);

    System.out.println("Current color: Red?");
    System.out.println(light.isRed()); // true

    light.changeColor("Green", 45);
    System.out.println("Is it green now?");
    System.out.println(light.isGreen()); // true
  }
}
