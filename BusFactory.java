package Busmanagement;

class BusFactory {
    public static BusManager createBus(String type) {
        switch(type.toLowerCase()) {
            case "city": return new CityBus(true);
            case "express": return new ExpressBus(true);
            case "luxury": return new LuxuryBus(true);
            case "school": return new SchoolBus("Green School");
            case "tourist": return new TouristBus("John");
            case "electric": return new ElectricBus(300);
            default: throw new IllegalArgumentException("Invalid bus type");
        }
    }
}