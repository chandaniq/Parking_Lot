public interface ParkingSpotState {
    void parkVehicle(ParkingSpot spot, Vehicle vehicle);
    void removeVehicle(ParkingSpot spot);
    boolean isAvailable();
    String getStateName();
}

