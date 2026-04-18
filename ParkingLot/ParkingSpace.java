public class ParkingSpace {

    EntryGate entryGate;
    ExitGate exitGate;

    ParkingSpace(int a, int b, int c, int d)
    {
        this.entryGate = new EntryGate(a,b,c,d);
        this.exitGate = new ExitGate();
    }

    public Ticket enterVehicle(Vehicle v, int t)
    {
        return entryGate.giveTicket(v,t);
    }

    public Receipt exitVehicle(Vehicle v, int t)
    {
        return exitGate.exit(v, t);
    }
    
}
