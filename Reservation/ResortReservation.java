package Reservation;

public class ResortReservation extends Reservation {
  private int roomNumber;

  public ResortReservation(String reservationID, String customerName, String date, int roomNumber) {
    super(reservationID, customerName, date);
    this.roomNumber = roomNumber;
  }

  public void modifyRoomNumber(int newRoomNumber) {
    this.roomNumber = newRoomNumber;
    System.out.println("Room number updated to: " + roomNumber);
  }

  @Override
  public void displayDetails() {
    super.displayDetails();
    System.out.println("Room Number: " + roomNumber);
  }
}
