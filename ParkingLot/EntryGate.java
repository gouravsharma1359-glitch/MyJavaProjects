public class EntryGate {

    TwoWheelerSlotManager tsManager;
    FourWheelerSlotManager fsManager;
    TicketManager tManager;

    EntryGate(int ts, int trs, int fs, int frs)
    {
        this.tsManager = new TwoWheelerSlotManager(ts, trs);
        this.fsManager = new FourWheelerSlotManager(fs, frs);
        this.tManager = new TicketManager();

    }
    public Ticket giveTicket(Vehicle v, int arrival) 
    {
        Slot s = null;
        if(v.wheel == 2)
        {
            if(v.isReserved)
                s= tsManager.giveResSlot();
            else
                s= tsManager.giveSlot();

        }
        else if(v.wheel == 4)
        {
            if(v.isReserved)
                s= fsManager.giveResSlot();
            else
                s= fsManager.giveSlot();
        }

        if(s==null)
            return null;

        Ticket t= tManager.giveTicket(v, arrival, s);
        
        return t;
    }
}
