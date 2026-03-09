import java.util.*;

public class ReservationSystem {

    List<Flight> flights = new ArrayList<>();

    public void addFlight(int id, String src, String dest, int seats) {
        flights.add(new Flight(id, src, dest, seats));
    }

    public void showFlights() {
        for (Flight f : flights)
            f.display();
    }

    public Flight getFlight(int id) {
        for (Flight f : flights)
            if (f.flightId == id)
                return f;
        return null;
    }
}