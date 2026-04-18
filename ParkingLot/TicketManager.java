public class TicketManager {
    
    public Ticket giveTicket(Vehicle v, int t, Slot s)
    {
        return new Ticket(t, s, v.vid);
    }
}
