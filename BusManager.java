package Busmanagement;
 
class BusManager extends Vehicle implements Bookable, Trackable {
    private String driverName;
    private String busNumber;
    private String routeAssigned;
    private int bookedSeats = 0;

    public BusManager() {}

    public BusManager(String vehicleId, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status, String driverName,
                      String busNumber, String routeAssigned) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status);
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeAssigned = routeAssigned;
    }

    public int getBookedSeats() { return bookedSeats; }

    @Override
    public void startVehicle() { System.out.println("Bus started"); }

    @Override
    public void stopVehicle() { System.out.println("Bus stopped"); }

    @Override
    public void calculateFuelConsumption() { System.out.println("Fuel calculated"); }

    @Override
    public boolean checkAvailability() {
        return bookedSeats < getCapacity();
    }

    @Override
    public void assignRoute(String route) { this.routeAssigned = route; }

    @Override
    public void updateLocation(String location) { setCurrentLocation(location); }

    @Override
    public void performMaintenanceCheck() { System.out.println("Maintenance OK"); }

    @Override
    public void generateVehicleReport() { System.out.println(this); }

    @Override
    public void bookSeat(int seats) {
        if (bookedSeats + seats <= getCapacity()) {
            bookedSeats += seats;
            System.out.println("Seat booked successfully");
        } else {
            System.out.println("Overbooking not allowed");
        }
    }

    @Override
    public void cancelBooking(int seats) {
        bookedSeats -= seats;
    }

    @Override
    public double calculateFare(double distance) {
        return distance * 100;
    }

    @Override
    public void trackLocation() {
        System.out.println("Current location: " + getCurrentLocation());
    }

    @Override
    public void updateStatus(String status) { setStatus(status); }
}
