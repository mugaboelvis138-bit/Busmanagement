package Busmanagement;

class Route {
    private String id, start, destination;
    private double distance;
    private String time;
    public Route(String id, String start, String destination, double distance, String time) {
        this.id = id; this.start = start; this.destination = destination; this.distance = distance; this.time = time;
    }
    public double getDistance() { return distance; }
}
