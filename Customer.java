public class Customer {
    private final String customerId;
    private final String name;
    private final ContactInfo contactInfo;
    private boolean hasPaid = false;

    public Customer(String customerId, String name, ContactInfo contactInfo) {
        this.customerId = customerId;
        this.name = name;
        this.contactInfo = contactInfo;
    }

    public Ticket parkVehicle(Vehicle vehicle, ParkingLot parkingLot, EntryGate entryGate) {
        System.out.println("Parking Vehicle: " + vehicle.getLicenseNumber() + " of type: " + vehicle.getVehicleType());
        ParkingSpot availableSpot = parkingLot.findAvailableSpots(vehicle.getVehicleType());
        if (availableSpot == null) {
            throw new IllegalStateException("No available parking spots for vehicle type: " + vehicle.getVehicleType());
        }
        availableSpot.parkVehicle(vehicle);
        // Issue ticket for the parked vehicle
        return entryGate.issueTicket(availableSpot,vehicle);
    }

    public void payAtInfoPortal(Ticket ticket, PaymentMethod paymentMethod) {
        ticket.updateExitTime(java.time.LocalDateTime.now());
        double fee = FeeCalculator.calculateFee(ticket.getHoursParked());
        switch (paymentMethod) {
            case CASH:
                // Process cash payment logic
                // e.g., print receipt, update cash register
                break;
            case CREDIT_CARD:
                // Process credit card payment logic
                // e.g., validate card, process transaction
                break;
        }
        System.out.println("Paid amount: $" + fee + " for ticket ID: " + ticket);
        ticket.markPaid();
    }

    public void payForTicket(Ticket ticket, ParkingAttendant attendant, PaymentMethod paymentMethod) {
        // Simulate payment to parking attendant
        ticket.updateExitTime(java.time.LocalDateTime.now());
        int hoursParked = ticket.getHoursParked();
        double fee = FeeCalculator.calculateFee(hoursParked);
        switch (paymentMethod) {
            case CASH:
                // Cash payment logic for attendant
                break;
            case CREDIT_CARD:
                // Credit card payment logic for attendant
                break;
        }
        ticket.markPaid();
        // Optionally, attendant can log the transaction
    }

    public void exit(Ticket ticket, ExitGate exitGate, PaymentMethod paymentMethod) {
        if (!ticket.isPaid()) {
            exitGate.payFee(ticket, paymentMethod);
        }
        exitGate.processExit(ticket);
    }

}
