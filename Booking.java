package Busmanagement;

class Booking {
    private String id;
    private Ticket ticket;
    private String status;
    public Booking(String id, Ticket ticket) {
        this.id = id; this.ticket = ticket; this.status = "PENDING";
    }
    public void confirm() { status = "CONFIRMED"; }
    public void cancel() { status = "CANCELLED"; }
}