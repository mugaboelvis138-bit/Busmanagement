package Busmanagement;

class LuxuryBus extends BusManager {
    private boolean sleeperSeats;
    public LuxuryBus(boolean sleeperSeats) { this.sleeperSeats = sleeperSeats; }
    public void startVehicle() { System.out.println("LuxuryBus smooth start"); }
    public String toString() { return "LuxuryBus Sleeper=" + sleeperSeats; }
}