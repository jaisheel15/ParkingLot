import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

class ParkingLot {
    private Map<SlotType, Double> rates = new HashMap<>();
    private Map<Integer, EntryGate> gates = new HashMap<>();

    public ParkingLot() {
        rates.put(SlotType.SMALL, 10.0);
        rates.put(SlotType.MEDIUM, 20.0);
        rates.put(SlotType.LARGE, 50.0);
    }

    public void addGate(int gateId, EntryGate gate) {
        gates.put(gateId, gate);
    }

    public ParkingTicket park(Vehicle vehicle, LocalDateTime entryTime, int gateId) {
        EntryGate gate = gates.get(gateId);
        ParkingSlot slot = gate.findNearestSlot(vehicle.getType());

        if (slot == null) {
            throw new RuntimeException("No slot available");
        }

        slot.park();
        return new ParkingTicket(vehicle, slot, entryTime);
    }

    public double exit(ParkingTicket ticket, LocalDateTime exitTime) {
        ParkingSlot slot = ticket.getSlot();
        slot.unpark();

        long hours = Duration.between(ticket.getEntryTime(), exitTime).toHours();
        if (hours == 0)
            hours = 1;

        return hours * rates.get(slot.getSlotType());
    }

    public void status(List<ParkingFloor> floors) {
        for (ParkingFloor floor : floors) {
            System.out.println("Floor " + floor);
        }
    }
}