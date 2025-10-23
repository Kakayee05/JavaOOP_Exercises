package TrafficLight;
public class TrafficLight {
  private String color;
  private int duration;

  public TrafficLight(String color, int duration) {
    this.color = color;
    this.duration = duration;
  }

  public boolean isRed() {
    return color.equalsIgnoreCase("red");
  }

  public boolean isGreen() {
    return color.equalsIgnoreCase("green");
  }

  public void changeColor(String newColor, int newDuration) {
    color = newColor;
    duration = newDuration;
    System.out.println("Traffic light changed to " + color + " for " + duration + " seconds.");
  }
}
