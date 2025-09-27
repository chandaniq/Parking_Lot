import java.util.*;

public class ParkingLot {
    private String name;
    private Address address;
    private EnumMap<VehicleType, List<SpotType>> vehicleSpotMapping;
    private int maxCapacity;
    private List<ParkingFloor> floors;
    private List<EntryGate> entryGates;
    private List<ExitGate> exitGates;

    private static ParkingLot instance;

    public static ParkingLot getInstance() {
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    private ParkingLot() {
        this.vehicleSpotMapping = new EnumMap<>(VehicleType.class);
        initializeVehicleSpotMapping();
        floors = new ArrayList<>();
        entryGates = new ArrayList<>();
        exitGates = new ArrayList<>();
        maxCapacity =2;
    }


    private void initializeVehicleSpotMapping() {
        vehicleSpotMapping.put(VehicleType.CAR, Arrays.asList(SpotType.COMPACT, SpotType.LARGE, SpotType.ELECTRIC));
        vehicleSpotMapping.put(VehicleType.TRUCK, Arrays.asList(SpotType.LARGE));
        vehicleSpotMapping.put(VehicleType.VAN, Arrays.asList(SpotType.LARGE, SpotType.COMPACT));
        vehicleSpotMapping.put(VehicleType.MOTORCYCLE, Arrays.asList(SpotType.MOTORCYCLE));
    }

    public synchronized void configureVehicleSpotMapping(VehicleType type, List<SpotType> spotTypes) {
        vehicleSpotMapping.put(type, spotTypes);
    }

    public synchronized void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public synchronized void addEntryGate(EntryGate gate) {
        entryGates.add(gate);
    }

    public synchronized void addExitGate(ExitGate gate) {
        exitGates.add(gate);
    }

    public synchronized boolean isSpotCompatible(Vehicle vehicle, ParkingSpot spot) {
        List<SpotType> allowedTypes = vehicleSpotMapping.get(vehicle.getVehicleType());
        return allowedTypes != null && allowedTypes.contains(spot.getSpotType());
    }
    public synchronized ParkingSpot findAvailableSpots(VehicleType vehicleType) {
        System.out.println("Finding spot for vehicle type: " + vehicleType);
        List<SpotType> allowedTypes = vehicleSpotMapping.get(vehicleType);
        for (ParkingFloor floor : floors) {
            for (SpotType type : allowedTypes) {
                ParkingSpot spot = floor.getAvailableSpotsByType(type);
                if (spot != null) {
                    return spot;
                }
            }
        }
        return null;
    }

    public int getCurrentVehicleCount() {
        int count = 0;
        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.getParkingSpots()) {
                if (!spot.isAvailable()) {
                    count++;
                }
            }
        }
        return count;
    }
    public boolean isFull() {
        System.out.println("Current Vehicle Count: " + getCurrentVehicleCount());
        System.out.println("Max Capacity: " + maxCapacity);
        return getCurrentVehicleCount() >= maxCapacity;
    }

}
