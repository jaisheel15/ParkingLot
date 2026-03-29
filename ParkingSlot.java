public class ParkingSlot {
    private int slotId;
    private SlotType slotType;
    private boolean isOccupied;

    public ParkingSlot(int slotId, SlotType slotType) {
        this.slotId = slotId;
        this.slotType = slotType;
        this.isOccupied = false;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void park(){
        this.isOccupied = true;
    }

    public void unpark(){
        this.isOccupied = false;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public int getSlotId() {
        return slotId;
    }

}
