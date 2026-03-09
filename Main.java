import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ReservationSystem system = new ReservationSystem();

        system.addFlight(101, "Delhi", "Mumbai", 3);
        system.addFlight(102, "Chandigarh", "Bangalore", 2);

        while (true) {

            System.out.println("\n--- Flight Reservation System ---");
            System.out.println("1. View Flights");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    system.showFlights();
                    break;

                case 2:
                    System.out.print("Enter Flight ID: ");
                    int fid = sc.nextInt();

                    Flight f = system.getFlight(fid);

                    if (f == null) {
                        System.out.println("Flight not found");
                        break;
                    }

                    System.out.print("Passenger ID: ");
                    int pid = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Passenger Name: ");
                    String name = sc.nextLine();

                    if (f.bookSeat(new Passenger(pid, name)))
                        System.out.println("Booking Successful");
                    else
                        System.out.println("No seats available");

                    break;

                case 3:
                    System.out.print("Flight ID: ");
                    int cfid = sc.nextInt();

                    Flight cf = system.getFlight(cfid);

                    if (cf == null) {
                        System.out.println("Flight not found");
                        break;
                    }

                    System.out.print("Passenger ID: ");
                    int cpid = sc.nextInt();

                    cf.cancelBooking(cpid);
                    System.out.println("Booking Cancelled");

                    break;

                case 4:
                    return;
            }
        }
    }
}