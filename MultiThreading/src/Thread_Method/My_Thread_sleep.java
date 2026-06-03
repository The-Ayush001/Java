package Thread_Method;

public class My_Thread_sleep extends Thread{
    @Override
    public void run() {
        System.out.println("Thread in running...");

        for (int i = 0; i < 5; i++) {
            try {
                System.out.println(i);
                Thread.sleep(500);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }

    static void main() {
        My_Thread_sleep t1 = new My_Thread_sleep();
        System.out.println("Thread sleep method:");
        System.out.println(t1.getName());

        t1.start();
    }
}
