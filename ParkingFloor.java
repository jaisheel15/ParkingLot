import java.util.*;

class ParkingFloor {
    private int floorId;
    private Map<SlotType, List<ParkingSlot>> slots;

    public ParkingFloor(int floorId) {
        this.floorId = floorId;
        slots = new HashMap<>();
        for (SlotType type : SlotType.values()) {
            slots.put(type, new ArrayList<>());
        }
    }

    public void addSlot(ParkingSlot slot) {
        slots.get(slot.getSlotType()).add(slot);
    }

    public ParkingSlot getAvailableSlot(VehicleType vehicleType) {
        List<SlotType> allowed = getAllowedSlots(vehicleType);

        for (SlotType type : allowed) {
            for (ParkingSlot slot : slots.get(type)) {
                if (!slot.isOccupied()) {
                    return slot;
                }
            }
        }
        return null;
    }

    private List<SlotType> getAllowedSlots(VehicleType vehicleType) {
        switch (vehicleType) {
            case BIKE:
                return List.of(SlotType.SMALL, SlotType.MEDIUM, SlotType.LARGE);
            case CAR:
                return List.of(SlotType.MEDIUM, SlotType.LARGE);
            case BUS:
                return List.of(SlotType.LARGE);
            default:
                return new ArrayList<>();
        }
    }
}