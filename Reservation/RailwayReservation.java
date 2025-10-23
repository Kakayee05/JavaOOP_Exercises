package Reservation;

public class RailwayReservation extends Reservation {
  private String seatNumber;

  public RailwayReservation(String reservationID, String customerName, String date, String seatNumber) {
    super(reservationID, customerName, date);
    this.seatNumber = seatNumber;
  }

  public void modifySeatNumber(String newSeatNumber) {
    this.seatNumber = newSeatNumber;
    System.out.println("Seat number updated to: " + seatNumber);
  }

  @Override
  public void displayDetails() {
    super.displayDetails();
    System.out.println("Seat Number: " + seatNumber);
  }
}
  