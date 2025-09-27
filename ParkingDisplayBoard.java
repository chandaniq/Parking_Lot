import java.util.Map;

public class ParkingDisplayBoard {
    public void updateBoard(Map<SpotType, Integer> availableSpots) {
        // Logic to update the display board with available spots
    }
    public void showFullStatus(boolean isFull) {
    }

    public void showParkingFullMessage() {
        // Logic to display 'Parking Full' message on the board
        System.out.println("Parking Full - No spaces available.");
    }

    public void showFreeSpots(Map<SpotType, ParkingSpot> freeSpots) {
        for (SpotType type : SpotType.values()) {
            ParkingSpot spot = freeSpots.get(type);
            if (spot != null && spot.isAvailable()) {
                System.out.println("Free " + type + " spot: " + spot.getSpotId());
            } else {
                System.out.println("No free " + type + " spots available.");
            }
        }
    }
}
