public class TwoWheelerSlotManager implements SlotManager {
    int slotCount;
    int resSlotCount;
    TwoSlot[] slots;
    TwoSlot[] reSlots;

    TwoWheelerSlotManager(int x, int y)
    {
        this.slotCount = x;
        this.resSlotCount = y;
        
        slots = new TwoSlot[x];
        for (int i = 0; i < x; i++) {
        slots[i] = new TwoSlot(); // or pass true if reserved
        }

        reSlots = new TwoSlot[y];
        for (int i = 0; i < y; i++) {
        reSlots[i] = new TwoSlot(true); // reserved slots
        }

    }

    public Slot giveSlot()
    {
        for (int i=0; i<this.slotCount; i++)
        {
            if(!slots[i].isOccupied)
            {
                slots[i].book(); 
                return slots[i];
            }
        }

        return null;
    }

    public Slot giveResSlot()
    {
        for (int i=0; i<this.resSlotCount; i++)
        {
            if(!reSlots[i].isOccupied)
            {
                reSlots[i].book(); 
                return reSlots[i];
            }
        }

        return null;
    }
}
