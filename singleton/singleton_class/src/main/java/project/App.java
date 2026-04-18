package main.java.project;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Runnable task = () -> {
            MySingle ob= MySingle.getInstance();
        ob.show();

        MySingle ob2= MySingle.getInstance();
        ob2.show();

        System.out.println("Are both objects same? " + (ob == ob2));

        System.out.println(Thread.currentThread().getName() +
                               " instance hash: " + ob.hashCode());
        };

        Thread t1= new Thread(task, "T1");
        Thread t2= new Thread(task, "T2");
        Thread t3= new Thread(task, "T3");

        t1.start();
        t2.start();
        t3.start();
    }
}
