package online_internship;

import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNumber;
    String category;  // Standard, Deluxe, Suite
    boolean isBooked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = false;
    }

    public String toString() {
        return "Room " + roomNumber + " (" + category + ") - " + (isBooked ? "Booked" : "Available");
    }
}

class Reservation {
    String guestName;
    Room room;

    Reservation(String guestName, Room room) {
        this.guestName = guestName;
        this.room = room;
    }

    public String toString() {
        return "Reservation: " + guestName + " -> Room " + room.roomNumber + " (" + room.category + ")";
    }
}

public class HotelReservationSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Room> rooms = new ArrayList<>();
    private static final ArrayList<Reservation> reservations = new ArrayList<>();

    public static void main(String[] args) {
        // Pre-load some rooms
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));

        while (true) {
            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View All Reservations");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> viewRooms();
                case 2 -> bookRoom();
                case 3 -> cancelReservation();
                case 4 -> viewReservations();
                case 5 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void viewRooms() {
        System.out.println("\n===== Room List =====");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    private static void bookRoom() {
        System.out.println("\n===== Book a Room =====");
        System.out.print("Enter guest name: ");
        String guestName = sc.nextLine();

        System.out.println("Available Rooms: ");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println(r.roomNumber + " (" + r.category + ")");
            }
        }

        System.out.print("Enter room number to book: ");
        int roomNumber = sc.nextInt();
        sc.nextLine();

        Room selectedRoom = null;
        for (Room r : rooms) {
            if (r.roomNumber == roomNumber && !r.isBooked) {
                selectedRoom = r;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not available or invalid!");
        } else {
            // Fake payment step
            if (processPayment()) {
                selectedRoom.isBooked = true;
                reservations.add(new Reservation(guestName, selectedRoom));
                System.out.println("✅ Booking confirmed! Room " + roomNumber + " reserved for " + guestName);
            } else {
                System.out.println("❌ Payment failed! Booking not completed.");
            }
        }
    }

    private static boolean processPayment() {
        System.out.println("\n===== Payment Section =====");
        System.out.print("Enter card number (16 digits): ");
        String cardNumber = sc.nextLine();

        System.out.print("Enter CVV (3 digits): ");
        String cvv = sc.nextLine();

        // Simple fake validation
        if (cardNumber.length() == 16 && cvv.length() == 3) {
            System.out.println("Processing payment...");
            try {
                Thread.sleep(1500); // simulate delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("✅ Payment Successful!");
            return true;
        } else {
            System.out.println("Invalid card details!");
            return false;
        }
    }

    private static void cancelReservation() {
        System.out.println("\n===== Cancel Reservation =====");
        System.out.print("Enter guest name: ");
        String guestName = sc.nextLine();

        Reservation toCancel = null;
        for (Reservation res : reservations) {
            if (res.guestName.equalsIgnoreCase(guestName)) {
                toCancel = res;
                break;
            }
        }

        if (toCancel == null) {
            System.out.println("No reservation found for " + guestName);
        } else {
            toCancel.room.isBooked = false;
            reservations.remove(toCancel);
            System.out.println("Reservation for " + guestName + " cancelled successfully!");
        }
    }

    private static void viewReservations() {
        System.out.println("\n===== All Reservations =====");
        if (reservations.isEmpty()) {
            System.out.println("No reservations yet.");
        } else {
            for (Reservation r : reservations) {
                System.out.println(r);
            }
        }
    }
}