public class TwoSlot implements Slot {
    boolean isOccupied;
    boolean isReserved;
    int cost = 20;
    
    TwoSlot()
    {
        this.isReserved = false;
        this.isOccupied = false;
    }

    TwoSlot(boolean isReserved)
    {
        this.isReserved = isReserved;
        this.isOccupied = false;
    }

    public void book()
    {
        this.isOccupied = true;
    }

    public void free()
    {
        this.isOccupied = false;
    }

    public int getCost()
    {
        return this.cost;
    }
}
