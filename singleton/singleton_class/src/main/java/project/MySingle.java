package main.java.project;

public class MySingle {
    private static volatile MySingle obj;

    private MySingle(){
        System.out.println("singleton constructor");
    }

    public static MySingle getInstance()
    {
        if(obj==null)
           {
            synchronized(MySingle.class)
            {
                if(obj==null)
                     obj= new MySingle();
            }
           }
        return obj;
    }

    public void show()
    {
        System.out.println("showing");
    }
}
