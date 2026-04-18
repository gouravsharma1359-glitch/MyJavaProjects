public class FourSlot implements Slot {
    boolean isOccupied;
    boolean isReserved;
    int cost = 40;
    
    FourSlot()
    {
        this.isReserved = false;
        this.isOccupied = false;
    }

    FourSlot(boolean isReserved)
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
