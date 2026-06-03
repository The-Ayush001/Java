package Thread_Method;

public class MyThread_run extends Thread{
    @Override
    public void run() {
        System.out.println("Thread in running...");
        System.out.println(Thread.currentThread().getState()+" State");
    }

    static void main() {
        MyThread_run t1 = new MyThread_run();
        System.out.println(t1.getName());
        System.out.println(t1.getState()+" State");

        t1.start();
        System.out.println(t1.getState()+" State");


    }
}
