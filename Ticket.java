package Busmanagement;

class Ticket {
    private String id;
    private Passenger passenger;
    private BusManager bus;
    private int seat;
    public Ticket(String id, Passenger p, BusManager b, int seat) {
        this.id = id; this.passenger = p; this.bus = b; this.seat = seat;
    }
    public double calculatePrice(double distance) {
        return bus.calculateFare(distance);
    }
}
