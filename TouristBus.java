package Busmanagement;

class TouristBus extends BusManager {
    private String guideName;
    public TouristBus(String guideName) { this.guideName = guideName; }
    public void startVehicle() { System.out.println("TouristBus tour start"); }
    public String toString() { return "TouristBus Guide=" + guideName; }
}
