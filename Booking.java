package codealpha;

public class Booking {

    private Customer customer;
    private Room room;

    public Booking(Customer customer, Room room) {
        this.customer = customer;
        this.room = room;
    }

    @Override
    public String toString() {
        return "Customer: " + customer.getName()
                + " | Room: "
                + room.getRoomNumber();
    }
}