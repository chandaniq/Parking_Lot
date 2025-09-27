import java.util.Map;

class ParkingDisplayBoardManager implements ParkingSpotObserver {
    private ParkingDisplayBoard displayBoard = new ParkingDisplayBoard();
    private ParkingFloor floor;

    public ParkingDisplayBoardManager(ParkingFloor floor) {
        this.floor = floor;
    }

    public void updateBoard(Map<SpotType, Integer> availableSpots) {
        displayBoard.updateBoard(availableSpots);
        boolean isFull = availableSpots.values().stream().allMatch(count -> count == 0);
        displayBoard.showFullStatus(isFull);
    }

    @Override
    public void onParkingSpotStateChanged(ParkingSpot spot) {
        // When a spot changes, update the board with the latest availability
        updateBoard(floor.getAvailableSpotCountByType());
    }
}
