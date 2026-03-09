import java.util.*;

public class Flight {

    int flightId;
    String source;
    String destination;
    int seats;

    List<Passenger> passengers = new ArrayList<>();

    public Flight(int flightId, String source, String destination, int seats) {
        this.flightId = flightId;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
    }

    public boolean bookSeat(Passenger p) {
        if (passengers.size() < seats) {
            passengers.add(p);
            return true;
        }
        return false;
    }

    public void cancelBooking(int passengerId) {
        passengers.removeIf(p -> p.passengerId == passengerId);
    }

    public void display() {
        System.out.println("Flight ID: " + flightId);
        System.out.println("From: " + source + " To: " + destination);
        System.out.println("Available Seats: " + (seats - passengers.size()));
        System.out.println("---------------------------");
    }
}