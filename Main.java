import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        RideDAO rideDAO = new RideDAO();
        BookingDAO bookingDAO = new BookingDAO();

        while (true) {
            System.out.println("\n--- Mini Uber Menu ---");
            System.out.println("1 - Add User");
            System.out.println("2 - Add Driver");
            System.out.println("3 - Show All Drivers");
            System.out.println("4 - Book a Ride");
            System.out.println("5 - Show All Bookings");
            System.out.println("6 - Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter password: ");
                    String password = sc.nextLine();
                    userDAO.addUser(new User(name, email, password));
                }
                case 2 -> {
                    System.out.print("Enter driver name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter vehicle: ");
                    String vehicle = sc.nextLine();
                    rideDAO.addDriver(new Driver(name, vehicle, true));
                }
                case 3 -> {
                    List<Driver> drivers = rideDAO.getAllDrivers();
                    for (Driver d : drivers) {
                        System.out.println(d.getId() + " - " + d.getName() + " - " + d.getVehicle() + " - Available: " + d.isAvailable());
                    }
                }
                case 4 -> {
                    System.out.print("Enter User ID: ");
                    int userId = sc.nextInt();
                    System.out.print("Enter Driver ID: ");
                    int driverId = sc.nextInt();
                    bookingDAO.bookRide(userId, driverId);
                }
                case 5 -> {
                    List<String> bookings = bookingDAO.getAllBookings();
                    for (String b : bookings) {
                        System.out.println(b);
                    }
                }
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }
}
