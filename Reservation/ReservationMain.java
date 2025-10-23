package Reservation;

public class ReservationMain {
  public static void main(String[] args) {
    ResortReservation resort = new ResortReservation("R001", "Alice Santos", "2025-11-05", 210);
    RailwayReservation railway = new RailwayReservation("T123", "Marco Reyes", "2025-11-05", "B12");

    System.out.println("=== Resort Reservation Details ===");
    resort.displayDetails();
    resort.checkStatus();
    resort.updateStatus("Confirmed");
    resort.modifyRoomNumber(215);

    System.out.println("\n=== Railway Reservation Details ===");
    railway.displayDetails();
    railway.checkStatus();
    railway.updateStatus("Cancelled");
    railway.modifySeatNumber("C5");
  }
}
