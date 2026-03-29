import java.util.List;

class EntryGate {
    private int gateId;
    private List<ParkingFloor> floors;

    public EntryGate(int gateId, List<ParkingFloor> floors) {
        this.gateId = gateId;
        this.floors = floors;
    }

    public ParkingSlot findNearestSlot(VehicleType type) {
        for (ParkingFloor floor : floors) {
            ParkingSlot slot = floor.getAvailableSlot(type);
            if (slot != null)
                return slot;
        }
        return null;
    }
}