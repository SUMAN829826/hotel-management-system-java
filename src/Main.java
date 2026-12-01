import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HotelManager manager = new HotelManager();
        manager.addRoom(new Room(101, "Standard", 1500));
        manager.addRoom(new Room(102, "Deluxe", 2800));
        manager.addRoom(new Room(201, "Suite", 4500));

        Scanner sc = new Scanner(System.in);
        int guestCounter = 1;

        while (true) {
            System.out.println("\n--- Hotel Management System ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Checkout & Generate Bill");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                manager.showAvailableRooms();
            } else if (choice == 2) {
                System.out.print("Guest Name: ");
                String name = sc.nextLine();
                System.out.print("Phone: ");
                String phone = sc.nextLine();
                System.out.print("Room Number: ");
                int roomNo = sc.nextInt();
                System.out.print("Number of Nights: ");
                int nights = sc.nextInt();

                Guest g = new Guest(guestCounter++, name, phone);
                manager.registerGuest(g);
                Reservation res = manager.createReservation(g, roomNo, nights);
                if (res != null) {
                    System.out.println("Booked! " + res);
                }
            } else if (choice == 3) {
                System.out.print("Enter Reservation ID: ");
                int id = sc.nextInt();
                manager.checkoutReservation(id);
            } else if (choice == 4) {
                break;
            }
        }
        sc.close();
    }
}
