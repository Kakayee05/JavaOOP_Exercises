package Event;

import java.util.ArrayList;

public class EventMain {
  public static void main(String[] args) {
    Seminar seminar = new Seminar("Tech Innovations", "2025-11-10", "City Convention Center", 5);
    ArrayList<String> performers = new ArrayList<>();
    performers.add("Taylor Swift");
    performers.add("Ed Sheeran");
    MusicalPerformance concert = new MusicalPerformance("Stars Live", "2025-11-10", "City Convention Center",
        performers);

    System.out.println("=== Seminar Details ===");
    seminar.displayDetails();

    System.out.println("\n=== Musical Performance Details ===");
    concert.displayDetails();

    System.out.println("\n=== Checking for Schedule Conflict ===");
    if (seminar.checkConflict(concert)) {
      System.out.println("Conflict detected! Both events are scheduled at the same location and date.");
    } else {
      System.out.println("No conflict in the schedule.");
    }
  }
}
