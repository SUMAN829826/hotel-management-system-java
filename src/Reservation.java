public class Reservation {
    private int reservationId;
    private Guest guest;
    private Room room;
    private int nights;
    private boolean checkedOut;

    public Reservation(int reservationId, Guest guest, Room room, int nights) {
        this.reservationId = reservationId;
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        this.checkedOut = false;
        room.setAvailable(false);
    }

    public int getReservationId() {
        return reservationId;
    }

    public double calculateBill() {
        return room.getPricePerNight() * nights;
    }

    public boolean isCheckedOut() {
        return checkedOut;
    }

    public void checkout() {
        this.checkedOut = true;
        room.setAvailable(true);
    }

    @Override
    public String toString() {
        return "Booking#" + reservationId + " | " + guest.getName()
                + " | Room " + room.getRoomNumber() + " | Nights: " + nights
                + " | Bill: ₹" + calculateBill() + " | Status: " + (checkedOut ? "Checked Out" : "Active");
    }
}
