import java.util.*;

public class ParkingFloor {
    private String floorId;
    private Map<SpotType, List<ParkingSpot>> spotTypeMap = new HashMap<>();
    private ParkingDisplayBoardManager displayBoardManager;

    public ParkingFloor(String floorId) {
        this.floorId = floorId;
        for (SpotType type : SpotType.values()) {
            spotTypeMap.put(type, new ArrayList<>());
        }
        this.displayBoardManager = new ParkingDisplayBoardManager(this);
    }

    public synchronized void addParkingSpot(ParkingSpot spot) {
        spotTypeMap.get(spot.getSpotType()).add(spot);
        spot.addObserver(displayBoardManager);
    }

    public synchronized boolean removeParkingSpot(String spotId) {
        for (List<ParkingSpot> spots : spotTypeMap.values()) {
            Iterator<ParkingSpot> it = spots.iterator();
            while (it.hasNext()) {
                ParkingSpot spot = it.next();
                if (spot.getSpotId().equals(spotId)) {
                    it.remove();
                    return true;
                }
            }
        }
        throw new NoSuchElementException("Parking spot with ID " + spotId + " not found.");
    }

    public synchronized ParkingSpot getAvailableSpotsByType(SpotType type) {
        for (ParkingSpot spot : spotTypeMap.get(type)) {
            if (spot.isAvailable()) {
                return spot;
            }
        }
        return null;
    }

    public synchronized Map<SpotType, Integer> getAvailableSpotCountByType() {
        Map<SpotType, Integer> countMap = new HashMap<>();
        for (SpotType type : SpotType.values()) {
            int count = 0;
            for (ParkingSpot spot : spotTypeMap.get(type)) {
                if (spot.isAvailable()) count++;
            }
            countMap.put(type, count);
        }
        return countMap;
    }

    public void updateDisplayBoard() {
        displayBoardManager.updateBoard(getAvailableSpotCountByType());
    }

    public String getFloorId() {
        return floorId;
    }

    public Map<SpotType, List<ParkingSpot>> getSpotTypeMap() {
        return spotTypeMap;
    }

    public ParkingSpot[] getParkingSpots() {
        List<ParkingSpot> allSpots = new ArrayList<>();
        for (List<ParkingSpot> spots : spotTypeMap.values()) {
            allSpots.addAll(spots);
        }
        return allSpots.toArray(new ParkingSpot[0]);
    }
}
