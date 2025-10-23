package Event;

public class Event {
  protected String eventName;
  protected String date;
  protected String location;

  public Event(String eventName, String date, String location) {
      this.eventName = eventName;
      this.date = date;
      this.location = location;
  }

  public void displayDetails() {
      System.out.println("Event Name: " + eventName);
      System.out.println("Date: " + date);
      System.out.println("Location: " + location);
  }

  public boolean checkConflict(Event otherEvent) {
      return this.date.equalsIgnoreCase(otherEvent.date) && this.location.equalsIgnoreCase(otherEvent.location);
  }
}
