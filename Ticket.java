import java.time.LocalDateTime;
import java.time.Duration;

public class Ticket {
    private String ticketId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private ParkingSpot parkingSpot;
    private Vehicle vehicle;
    private boolean isPaid;
    private double fee;

    public Ticket(String ticketId, LocalDateTime entryTime, ParkingSpot parkingSpot, Vehicle vehicle) {
        this.ticketId = ticketId;
        this.entryTime = entryTime;
        this.parkingSpot = parkingSpot;
        this.vehicle = vehicle;
        this.isPaid = false;
        this.fee = 0.0;
    }

    public int getHoursParked() {
        if (exitTime == null) {
            throw new IllegalStateException("Exit time is not set.");
        }
        if (entryTime.isAfter(exitTime)) {
            throw new IllegalStateException("Entry time cannot be after exit time.");
        }
        int duration = (int) Duration.between(entryTime, exitTime).toHours();
        return duration > 0 ? duration : 1;
    }

    public void updateExitTime(LocalDateTime exitTime) {
        if (entryTime != null && exitTime.isBefore(entryTime)) {
            throw new IllegalArgumentException("Exit time cannot be before entry time.");
        }
        this.exitTime = exitTime;
        this.fee = FeeCalculator.calculateFee(getHoursParked());
    }

    public double getFee() {
        return fee;
    }

    public void markPaid() {
        this.isPaid = true;
    }
    public boolean isPaid() {
        return isPaid;
    }
    public Vehicle getVehicle() {
        return vehicle;
    }
}
