public class ExitGate {
    private String gateId;
    private ParkingLot parkingLot;
    public ExitGate(String gateId,ParkingLot parkingLot) {
        this.gateId = gateId;
        this.parkingLot = parkingLot;
    }
    public void processExit(Ticket ticket) {
        if (verifyPayment(ticket)) {
            // Logic to open the gate for the vehicle to exit
        } else {
            throw new IllegalStateException("Payment verification failed. Cannot exit.");
        }
    }
    private boolean verifyPayment(Ticket ticket) {
        // Logic to verify if the ticket has been paid
        return ticket != null && ticket.isPaid();
    }

    public Object getId() {
        return gateId;
    }

    public double payFee(Ticket ticket,PaymentMethod paymentMethod) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null");
        }
        ticket.updateExitTime(java.time.LocalDateTime.now());
        int hoursParked = ticket.getHoursParked();
        double fee = FeeCalculator.calculateFee(hoursParked);
        ticket.markPaid();
        return fee;
    }
}
