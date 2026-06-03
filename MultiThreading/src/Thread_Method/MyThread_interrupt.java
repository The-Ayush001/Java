package Thread_Method;

public class MyThread_interrupt extends Thread {
    @Override
    public void run() {
        try { // interrupt method call -> catch black execute

            System.out.println("Thread is Running....");
            Thread.sleep(1000);
            System.out.println("try black execute completely.");

        }
        catch (InterruptedException e) {
            System.out.println("Thread interrupt: " + e);
        }
    }
    public static void main() {
        MyThread_interrupt t1 = new MyThread_interrupt();
        t1.start();
        t1.interrupt();
    }
}
