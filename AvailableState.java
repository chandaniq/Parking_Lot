public class AvailableState implements ParkingSpotState {
    @Override
    public void parkVehicle(ParkingSpot spot, Vehicle vehicle) {
        spot.setParkedVehicle(vehicle);
        spot.setState(new OccupiedState());
        spot.notifyObservers();
    }
    @Override
    public void removeVehicle(ParkingSpot spot) {
        throw new IllegalStateException("Spot is already available.");
    }
    @Override
    public boolean isAvailable() {
        return true;
    }
    @Override
    public String getStateName() {
        return "Available";
    }
}

