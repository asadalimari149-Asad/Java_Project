import java.util.ArrayList;
import java.util.Scanner;

enum RoomType { STANDARD, DELUXE, SUITE }

class Room {
    int roomNumber;
    RoomType type;
    double price;
    boolean isBooked = false;

    Room(int roomNumber, RoomType type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
    }
}

class Reservation {
    String customerName;
    int roomNumber;
    RoomType type;
    double amount;

    Reservation(String customerName, int roomNumber, RoomType type, double amount) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.type = type;
        this.amount = amount;
    }
}

public class project {
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize rooms
        rooms.add(new Room(101, RoomType.STANDARD, 5000));
        rooms.add(new Room(102, RoomType.STANDARD, 5000));
        rooms.add(new Room(201, RoomType.DELUXE, 8000));
        rooms.add(new Room(301, RoomType.SUITE, 15000));

        while (true) {
            System.out.println("\n*=*=*=*=*=* HOTEL MANAGEMENT SYSTEM *=*=*=*=*=*");
            System.out.println("\n\t1. Search Rooms  \n\t2. Book Room  \n\t3. Cancel  \n\t4. View Bookings  \n\t5. Exit");
            System.out.print("\n\tChoice: ");
            int choice = sc.nextInt();

            if (choice == 1) searchRooms();
            else if (choice == 2) bookRoom();
            else if (choice == 3) cancelReservation();
            else if (choice == 4) viewBookings();
            else if (choice == 5) break;
        }
    }

    static void searchRooms() {
        System.out.println("\n--- AVAILABLE ROOMS ---");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.printf("Room %d | %s | Rs %.0f\n", r.roomNumber, r.type, r.price);
            }
        }
    }

    static void bookRoom() {
        sc.nextLine();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        searchRooms();
        System.out.print("\nEnter room number to book: ");
        int roomNum = sc.nextInt();
        
        for (Room r : rooms) {
            if (r.roomNumber == roomNum && !r.isBooked) {
                r.isBooked = true;
                reservations.add(new Reservation(name, r.roomNumber, r.type, r.price));
                System.out.println("\nPayment Simulation: Rs " + r.price + " paid successfully!");
                System.out.println("Room " + roomNum + " booked for " + name);
                return;
            }
        }
        System.out.println("Room not available!");
    }

    static void cancelReservation() {
        System.out.print("Enter room number to cancel: ");
        int roomNum = sc.nextInt();
        for (Room r : rooms) {
            if (r.roomNumber == roomNum && r.isBooked) {
                r.isBooked = false;
                reservations.removeIf(res -> res.roomNumber == roomNum);
                System.out.println("\nReservation cancelled for Room " + roomNum);
                return;
            }
        }
        System.out.println("No booking found!");
    }

    static void viewBookings() {
        System.out.println("\n--- ALL BOOKINGS ---");
        if (reservations.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }
        for (Reservation res : reservations) {
            System.out.printf("Name: %s | Room: %d | Type: %s | Paid: Rs %.0f\n", 
                res.customerName, res.roomNumber, res.type, res.amount);
        }
    }
}