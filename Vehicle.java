public class Vehicle {
    private String licensePlate;
    private VehicleType vehicleType;
    private Customer owner;

    public Vehicle(String licensePlate, VehicleType vehicleType) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.owner = owner;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
    public String getLicensePlate() {
        return licensePlate;
    }
    public Customer getOwner() {
        return owner;
    }

    public String getLicenseNumber() {
        return licensePlate;
    }
}
