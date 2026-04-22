package Busmanagement;

class ElectricBus extends BusManager {
    private double batteryCapacity;
    public ElectricBus(double batteryCapacity) { this.batteryCapacity = batteryCapacity; }
    public void calculateFuelConsumption() { System.out.println("Battery usage"); }
    public String toString() { return "ElectricBus Battery=" + batteryCapacity; }
}
