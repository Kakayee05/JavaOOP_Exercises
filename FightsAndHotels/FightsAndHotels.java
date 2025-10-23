package FightsAndHotels;

import java.util.ArrayList;

public class FightsAndHotels {

  private ArrayList<Plane> planes = new ArrayList<>();
  private ArrayList<Hotel> hotels = new ArrayList<>();

  public void addPlane(String name, String location, int price) {
    planes.add(new Plane(name, location, price));
  }

  public void addHotel(String name, String rating, int price) {
    hotels.add(new Hotel(name, rating, price));
  }

  public void searchFlights() {
    System.out.println("\n--- Available Flights ---");
    for (Plane p : planes) {
      System.out.println("Flight: " + p.planeName + " | Location: " + p.location + " | Price: ₱" + p.price);
    }
  }

  public void searchHotels() {
    System.out.println("\n--- Available Hotels ---");
    for (Hotel h : hotels) {
      System.out.println("Hotel: " + h.hotelName + " | Rating: " + h.rating + " | Price: ₱" + h.price);
    }
  }

  public void bookHotel(String name) {
    for (Hotel h : hotels) {
      if (h.hotelName.equalsIgnoreCase(name)) {
        System.out.println("Successfully booked hotel: " + h.hotelName);
        return;
      }
    }
    System.out.println("Hotel not found: " + name);
  }

  public void cancelFlight(String name) {
    for (Plane p : planes) {
      if (p.planeName.equalsIgnoreCase(name)) {
        System.out.println("Cancelled flight reservation for: " + p.planeName);
        return;
      }
    }
    System.out.println("Flight not found: " + name);
  }

  public void cancelHotel(String name) {
    for (Hotel h : hotels) {
      if (h.hotelName.equalsIgnoreCase(name)) {
        System.out.println("Cancelled hotel reservation for: " + h.hotelName);
        return;
      }
    }
    System.out.println("Hotel not found: " + name);
  }

  private class Plane {
    private String planeName;
    private String location;
    private int price;

    public Plane(String planeName, String location, int price) {
      this.planeName = planeName;
      this.location = location;
      this.price = price;
    }
  }

  private class Hotel {
    private String hotelName;
    private String rating;
    private int price;

    public Hotel(String hotelName, String rating, int price) {
      this.hotelName = hotelName;
      this.rating = rating;
      this.price = price;
    }
  }
}