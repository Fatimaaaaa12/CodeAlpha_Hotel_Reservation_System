package codealpha;

import java.util.ArrayList;
import java.util.Scanner;

public class Hotel {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {

        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Deluxe", 3500));
        rooms.add(new Room(103, "Suite", 5000));

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                viewRooms();
                break;

            case 2:
                bookRoom(sc);
                break;

            case 3:
                viewBookings();
                break;

            case 4:
                cancelBooking(sc);
                break;

            case 5:
                System.out.println("Thank You!");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }

    public static void viewRooms() {

        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    public static void bookRoom(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNo) {

                if (!room.isBooked()) {

                    room.setBooked(true);

                    Customer customer = new Customer(name);
                    Booking booking = new Booking(customer, room);

                    bookings.add(booking);

                    System.out.println("Room Booked Successfully.");
                } else {
                    System.out.println("Room Already Booked.");
                }

                return;
            }
        }

        System.out.println("Room Not Found.");
    }

    public static void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No Booking Found.");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    public static void cancelBooking(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNo) {

                room.setBooked(false);

                System.out.println("Booking Cancelled.");

                return;
            }
        }

        System.out.println("Room Not Found.");
    }
}