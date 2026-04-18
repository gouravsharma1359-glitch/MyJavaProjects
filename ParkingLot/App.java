public class App{
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        ParkingSpace parkingSpace= new ParkingSpace(2,2,2,2);

        Vehicle v1= new Vehicle(2, 1);
        Ticket t= parkingSpace.enterVehicle(v1, 0);
        if(t==null)
            System.out.println("No Slot available for this vehicle");
        else
            v1.assignTicket(t);

        Vehicle v2= new Vehicle(2, 1);
        Ticket t2= parkingSpace.enterVehicle(v2, 0);
        if(t2==null)
            System.out.println("No Slot available for this vehicle");
        else
            v2.assignTicket(t2);

        Vehicle v3= new Vehicle(2, 1);
        Ticket t3= parkingSpace.enterVehicle(v3, 1);
        if(t3==null)
            System.out.println("No Slot available for this vehicle");
        else
            v3.assignTicket(t3);

        Receipt r1= parkingSpace.exitVehicle(v1, 2);
        if(r1==null)
            System.out.println("No Receipt received for this vehicle");
        else
            System.out.println(r1);

        t3= parkingSpace.enterVehicle(v3, 2);
        if(t3==null)
            System.out.println("No Slot available for this vehicle");
        else
            v3.assignTicket(t3);
    }
}