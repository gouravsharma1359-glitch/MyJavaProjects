public class Vehicle {
    public Ticket ticket;
    boolean isReserved;
    int wheel;
    int vid;

    Vehicle(int wh, int vid){
        this.isReserved = false;
        this.wheel = wh;
        this.vid = vid;
    }

    Vehicle(int wh, int vid, boolean isReserved)
    {
        this.isReserved = isReserved;
        this.wheel = wh;
        this.vid = vid;
    }
    
    public void freeSlot()
    {
        ticket.slot.free();
    }

    public void assignTicket(Ticket t)
    {
        this.ticket = t;
        System.out.println("assigned ticket to vehicle" + vid);
    }
}
