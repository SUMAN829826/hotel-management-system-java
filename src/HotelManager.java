import java.util.ArrayList;
import java.util.List;

public class HotelManager {
    private List<Room> rooms = new ArrayList<>();
    private List<Guest> guests = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();
    private int nextReservationId = 101;

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void registerGuest(Guest guest) {
        guests.add(guest);
    }

    public void showAvailableRooms() {
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r);
            }
        }
    }

    public Reservation createReservation(Guest guest, int roomNumber, int nights) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && r.isAvailable()) {
                Reservation res = new Reservation(nextReservationId++, guest, r, nights);
                reservations.add(res);
                return res;
            }
        }
        System.out.println("Room not available or invalid room number.");
        return null;
    }

    public void checkoutReservation(int reservationId) {
        for (Reservation res : reservations) {
            if (res.getReservationId() == reservationId && !res.isCheckedOut()) {
                res.checkout();
                System.out.println("Checked out! Final Bill: ₹" + res.calculateBill());
                return;
            }
        }
        System.out.println("Active reservation not found.");
    }
}
