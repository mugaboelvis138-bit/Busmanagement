package Busmanagement;

class ExpressBus extends BusManager {
    private boolean airConditioned;
    public ExpressBus(boolean ac) { this.airConditioned = ac; }
    public void startVehicle() { System.out.println("ExpressBus fast start"); }
    public double calculateFare(double distance) { return distance * 150; }
    public String toString() { return "ExpressBus AC=" + airConditioned; }
}
