package Busmanagement;

interface Bookable {
    void bookSeat(int seats);
    void cancelBooking(int seats);
    double calculateFare(double distance);
}