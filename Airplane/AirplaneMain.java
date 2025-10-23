package Airplane;

public class AirplaneMain {
  public static void main(String[] args) {
    Airplane plane1 = new Airplane("PR123", "Tokyo", "10:30 AM" , false);

    plane1.checkFlightStatus();
    plane1.getDepartureTime();

    // Delay the flight
    plane1.delayFlight("12:00 PM");

    plane1.checkFlightStatus();
    plane1.getDepartureTime();
  }
}
