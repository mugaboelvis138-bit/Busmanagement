package Busmanagement;

class SchoolBus extends BusManager {
    private String schoolName;
    public SchoolBus(String schoolName) { this.schoolName = schoolName; }
    public void startVehicle() { System.out.println("SchoolBus started safely"); }
    public String toString() { return "SchoolBus School=" + schoolName; }
}