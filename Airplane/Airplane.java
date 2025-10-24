package Airplane;

public class Airplane {
  private String flightNumber;
  private String destination;
  private String departureTime;
  private boolean isDelay;

  public Airplane(String flightNumber, String destination, String departureTime, boolean isDelay) {
    this.flightNumber = flightNumber;
    this.destination = destination;
    this.departureTime = departureTime;
    this.isDelay = isDelay;
  }

  public void checkFlightStatus() {
    if (isDelay) {
      System.out.println("Flight to " + flightNumber + " to " + destination + " is delayed.");
    } else {
      System.out.println("Flight " + flightNumber + " to " + destination + " is not delayed.");
    }
  }

  public void getDepartureTime() {
    System.out.println("Current departure time for flight " + flightNumber + ": " + departureTime);
  }

  public void delayFlight(String newDepartureTime) {
    this.isDelay = true;
    String oldDepartureTime = departureTime;
    this.departureTime = newDepartureTime;

    System.out
        .println("The Flight " + flightNumber + " has been delayed from " + oldDepartureTime + " to " + departureTime);

  }

}
