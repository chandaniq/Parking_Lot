public class ParkingLotApp {
    public static void main(String[] args) {
        System.out.println("Welcome to the Parking Lot Management System!");
        // Here you can add code to initialize the parking lot, vehicles, and spots

        //Create Parking Lot
        ParkingSpot parkingSpot = new ParkingSpot("A1", SpotType.COMPACT);
        ParkingSpot electricSpot = new ParkingSpot("E1", SpotType.ELECTRIC);
        ParkingSpot motorcycleSpot = new ParkingSpot("M1", SpotType.MOTORCYCLE);

        ParkingFloor parkingFloor1 = new ParkingFloor("floor1");
        ParkingFloor parkingFloor2 = new ParkingFloor("floor2");

        parkingFloor1.addParkingSpot(parkingSpot);
        parkingFloor1.addParkingSpot(motorcycleSpot);
        parkingFloor2.addParkingSpot(electricSpot);

        ParkingLot parkingLot = ParkingLot.getInstance();

        parkingLot.addFloor(parkingFloor1);
        parkingLot.addFloor(parkingFloor2);

        EntryGate entryGate = new EntryGate("EG1",parkingLot);
        ExitGate exitGate = new ExitGate("XG1",parkingLot);

        parkingLot.addEntryGate(entryGate);
        parkingLot.addExitGate(exitGate);

        Customer customer = new Customer("CUST001", "John Doe", new ContactInfo("123-456-7890", "  john@gmailc.com"));
        Vehicle car = new Vehicle("ABC123", VehicleType.CAR);

        Ticket ticket = customer.parkVehicle(car, parkingLot, entryGate);
        customer.payAtInfoPortal(ticket, PaymentMethod.CREDIT_CARD);

        customer.exit(ticket, exitGate, PaymentMethod.CREDIT_CARD);

    }
}
