package Thread_Method;

public class My_Thread_join extends Thread{
    @Override
    public void run() {
        System.out.println("Thread in running...");

        try {
            Thread.sleep(5000);
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() throws InterruptedException {
        My_Thread_join t1 = new My_Thread_join();
        System.out.println("Thread sleep method:");
        System.out.println(t1.getName());

        t1.start();
        System.out.println(t1.getState()+" State");

        // join method ->  first thread (t1) execute completely then any things are print.
        t1.join();
        System.out.println(t1.getState()+" State");

        System.out.println("Ayush");
    }
}
