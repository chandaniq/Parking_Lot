public class EntryGate {
    ParkingDisplayBoard parkingDisplayBoard;
    String gateId;
    ParkingLot parkingLot;
    public EntryGate(String gateId,ParkingLot parkingLot) {
        this.gateId = gateId;
        this.parkingDisplayBoard = new ParkingDisplayBoard();
        this.parkingLot = parkingLot;
    }

    public Ticket issueTicket(ParkingSpot parkingSpot, Vehicle vehicle) {
        if (parkingLot.isFull()) {
            System.out.println("Parking Full - No spaces available at entry panel.");
            parkingDisplayBoard.showParkingFullMessage();
            return null;
        }
        // Logic to issue a ticket to the customer for the vehicle and parking spot
        return new Ticket("TICKET123", java.time.LocalDateTime.now(), parkingSpot,vehicle);
    }

    public Object getId() {
        return gateId;
    }
}
