package Busmanagement;

import java.util.Scanner;

public class BusSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

    
        System.out.print("Enter bus type (city/express/luxury/school/tourist/electric): ");
        String type = sc.nextLine();

        BusManager bus = BusFactory.createBus(type);
        bus.setVehicleId("B1");
        bus.setVehicleName(type + " Bus");
        bus.setCapacity(50);
        bus.setFuelType("Diesel");
        bus.setCurrentLocation("Kigali");
        bus.setStatus("READY");
        bus.assignRoute("Kigali → Huye");

        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        String phone;
        do {
            System.out.print("Enter phone (e.g. 078xxxxxxx): ");
            phone = sc.nextLine();
            
        } while (!InputValidator.isValidPhone(phone));

        Passenger p = new Passenger("P1", name, phone, "email@test.com");

        
        bus.bookSeat(1);

        Route route = new Route("R1", "Kigali", "Huye", 10, "1hr");

        Ticket ticket = new Ticket("T1", p, bus, 1);
        double price = ticket.calculatePrice(route.getDistance());

        Booking booking = new Booking("BK1", ticket);
        booking.confirm();

        
        Payment pay = new Payment("PAY1", price);
        pay.process();

        
        bus.trackLocation();

        
        System.out.println("========== BOOKING SUMMARY ==========");
        System.out.println("Passenger Name: " + name);
        System.out.println("Phone: " + phone);

        System.out.println("Bus Details:");
        System.out.println("Type: " + type + " Bus");
        System.out.println("Capacity: " + bus.getCapacity());
        System.out.println("Route: Kigali → Huye");

        System.out.println("Ticket Details:");
        System.out.println("Ticket ID: T1");
        System.out.println("Seat Number: 1");
        System.out.println("Price: " + price);

        System.out.println("Booking Status: CONFIRMED");
        System.out.println("Payment Status: PAID");

        System.out.println("====================================");
    }
}

