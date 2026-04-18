public class Receipt {
    int money;
    int exitTime;
    int vid;

    Receipt(int m, int e, int v)
    {
        this.money = m;
        this.exitTime = e;
        this.vid = v;
    }

    public String toString()
    {
        String s= "Vehicle with vid "+this.vid+" exited on time "+ this.exitTime+ " after paying "+this.money;
        return s;
    }
}
