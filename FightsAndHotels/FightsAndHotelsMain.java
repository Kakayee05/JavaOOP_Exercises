package FightsAndHotels;

public class FightsAndHotelsMain {
  public static void main(String[] args) {
    FightsAndHotels system = new FightsAndHotels();

    system.addPlane("PR102", "Manila to Tokyo", 15000);
    system.addPlane("SQ921", "Manila to Singapore", 10500);

    system.addHotel("Hotel A", "4 Stars", 3000);
    system.addHotel("Hotel B", "5 Stars", 5500);

    system.searchFlights();
    system.searchHotels();

    system.bookHotel("Hotel A");

    system.cancelFlight("PR102");
    system.cancelHotel("Hotel B");
  }
}
