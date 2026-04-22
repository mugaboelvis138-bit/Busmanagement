package Busmanagement;

class CityBus extends BusManager {
    private boolean hasWifi;
    public CityBus(boolean hasWifi) { this.hasWifi = hasWifi; }
    public void startVehicle() { System.out.println("CityBus started"); }
    public double calculateFare(double distance) { return distance * 50; }
    public String toString() { return "CityBus WiFi=" + hasWifi; }
}
