public class ExitGate {
    Payment pay;

    ExitGate()
    {
        this.pay = new Payment();
    }
    public Receipt exit(Vehicle v, int t)
    {
        if(v.ticket == null)
        {
            System.out.println("No ticket for this vehicle");
        }

        int c= v.ticket.slot.getCost();
        int m= (t- v.ticket.arrival)*c;
        v.freeSlot();
        if(pay.makePayment(m))
            return new Receipt(m,t,v.vid);

        return null;

    }
}
