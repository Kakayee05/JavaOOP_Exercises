package Reservation;

public class Reservation {
  protected String reservationID;
  protected String customerName;
  protected String date;
  protected String status;

  public Reservation(String reservationID, String customerName, String date) {
    this.reservationID = reservationID;
    this.customerName = customerName;
    this.date = date;
    this.status = "Pending";
  }

  public void checkStatus() {
    System.out.println("Reservation Status: " + status);
  }

  public void updateStatus(String newStatus) {
    this.status = newStatus;
    System.out.println("Status updated to: " + status);
  }

  public void displayDetails() {
    System.out.println("Reservation ID: " + reservationID);
    System.out.println("Customer Name: " + customerName);
    System.out.println("Date: " + date);
    System.out.println("Status: " + status);
  }
}
