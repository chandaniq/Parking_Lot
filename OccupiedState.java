public class OccupiedState implements ParkingSpotState {
    @Override
    public void parkVehicle(ParkingSpot spot, Vehicle vehicle) {
        throw new IllegalStateException("Parking spot is already occupied.");
    }
    @Override
    public void removeVehicle(ParkingSpot spot) {
        spot.setParkedVehicle(null);
        spot.setState(new AvailableState());
        spot.notifyObservers();
    }
    @Override
    public boolean isAvailable() {
        return false;
    }
    @Override
    public String getStateName() {
        return "Occupied";
    }
}

