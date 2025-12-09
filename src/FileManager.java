import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String ROOMS_FILE = "rooms.txt";
    private static final String BOOKINGS_FILE = "bookings.txt";

    public static void saveRooms(ArrayList<Room> rooms) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ROOMS_FILE))) {
            for (Room r : rooms) {
                bw.write(r.getRoomNumber() + "," + r.getCategory() + "," + r.isBooked());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveBookings(ArrayList<Booking> bookings) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKINGS_FILE))) {
            for (Booking b : bookings) {
                bw.write(b.getCustomerName() + "," + b.getRoomNumber() + "," + b.getPaymentStatus());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Room> loadRooms() {
        ArrayList<Room> rooms = new ArrayList<>();
        File f = new File(ROOMS_FILE);

        if (!f.exists()) {
            rooms.add(new Room(101, "Standard"));
            rooms.add(new Room(102, "Standard"));
            rooms.add(new Room(201, "Deluxe"));
            rooms.add(new Room(202, "Deluxe"));
            rooms.add(new Room(301, "Suite"));
            rooms.add(new Room(302, "Suite"));
            saveRooms(rooms);
            return rooms;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                Room r = new Room(Integer.parseInt(d[0]), d[1]);
                r.setBooked(Boolean.parseBoolean(d[2]));
                rooms.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return rooms;
    }

    public static ArrayList<Booking> loadBookings() {
        ArrayList<Booking> bookings = new ArrayList<>();
        File f = new File(BOOKINGS_FILE);

        if (!f.exists()) return bookings;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                bookings.add(new Booking(data[0], Integer.parseInt(data[1]), data[2]));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return bookings;
    }
}

