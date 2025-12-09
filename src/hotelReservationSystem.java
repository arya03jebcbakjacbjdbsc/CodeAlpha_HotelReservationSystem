import java.util.ArrayList;
import java.util.Scanner;

public class hotelReservationSystem {

    private static ArrayList<Room> rooms;
    private static ArrayList<Booking> bookings;

    public static void main(String[] args) {

        rooms = FileManager.loadRooms();
        bookings = FileManager.loadBookings();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> viewAvailableRooms();
                case 2 -> bookRoom(sc);
                case 3 -> cancelBooking(sc);
                case 4 -> viewBookings();
                case 5 -> exitSystem();
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    private static void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        rooms.stream().filter(r -> !r.isBooked())
                .forEach(r -> System.out.println(r.getRoomNumber() + " | " + r.getCategory()));
    }

    private static void bookRoom(Scanner sc) {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        viewAvailableRooms();

        System.out.print("Enter room number to book: ");
        int roomNumber = sc.nextInt();
        sc.nextLine();

        Room selected = rooms.stream()
                .filter(r -> r.getRoomNumber() == roomNumber && !r.isBooked())
                .findFirst().orElse(null);

        if (selected == null) {
            System.out.println("Room not available.");
            return;
        }

        System.out.print("Simulate payment (PAID/FAILED): ");
        String payment = sc.nextLine();

        if (payment.equalsIgnoreCase("PAID")) {
            selected.setBooked(true);
            bookings.add(new Booking(name, roomNumber, "PAID"));
            System.out.println("Booking successful!");
        } else {
            System.out.println("Payment failed.");
        }
    }

    private static void cancelBooking(Scanner sc) {
        System.out.print("Enter room number to cancel: ");
        int roomNum = sc.nextInt();

        Booking found = bookings.stream()
                .filter(b -> b.getRoomNumber() == roomNum)
                .findFirst().orElse(null);

        if (found != null) {
            bookings.remove(found);
            rooms.stream()
                    .filter(r -> r.getRoomNumber() == roomNum)
                    .forEach(r -> r.setBooked(false));
            System.out.println("Booking cancelled.");
        } else {
            System.out.println("No booking found.");
        }
    }

    private static void viewBookings() {
        System.out.println("\n--- Current Bookings ---");
        bookings.forEach(b -> System.out.println(b));
    }

    private static void exitSystem() {
        FileManager.saveRooms(rooms);
        FileManager.saveBookings(bookings);
        System.out.println("Data saved. Exiting...");
    }
}
