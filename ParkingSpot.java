import java.util.List;
import java.util.ArrayList;

public class ParkingSpot {
    private String spotId;
    private SpotType spotType;
    private boolean isOccupied;
    private ElectricPanel electricPanel;
    private Vehicle parkedVehicle;
    private List<ParkingSpotObserver> observers = new ArrayList<>();
    private ParkingSpotState parkingSpotState;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        if (spotType == SpotType.ELECTRIC) {
            this.electricPanel = new ElectricPanel(spotId);
        }
        this.parkingSpotState = new AvailableState();
    }

    public String getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public boolean isAvailable() {
        return parkingSpotState.isAvailable();
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public synchronized void addObserver(ParkingSpotObserver observer) {
        observers.add(observer);
    }

    public synchronized void removeObserver(ParkingSpotObserver observer) {
        observers.remove(observer);
    }

    // Changed from private to package-private for State Pattern access
    void notifyObservers() {
        // Synchronize on this to avoid concurrent modification of observers
        synchronized (this) {
            for (ParkingSpotObserver observer : observers) {
                observer.onParkingSpotStateChanged(this);
            }
        }
    }

    public synchronized void parkVehicle(Vehicle vehicle) {
        parkingSpotState.parkVehicle(this, vehicle);
    }

    public synchronized void removeVehicle() {
        parkingSpotState.removeVehicle(this);
    }

    public ElectricPanel getElectricPanel() {
        if (spotType == SpotType.ELECTRIC) {
            return electricPanel;
        }
        return null;
    }

    public void setState(ParkingSpotState state) {
        this.parkingSpotState = state;
    }
    public void setParkedVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
    }
    public String getStateName() {
        return parkingSpotState.getStateName();
    }
}
