package Thread_Method;

public class MyThread_setDaemon extends Thread{
    @Override
    public void run() {
        while(true){
            System.out.println("Ayush");
        }
    }

    static void main() {
        MyThread_setDaemon t1 = new MyThread_setDaemon();

        t1.setDaemon(true);

        t1.start();
        System.out.println("Main done");

        // t1.setDaemon(true) --> set the daemon thread
        // Daemon Thread are run in the background of the JVM
        // When JVM are running the "System.out.println("Main done");" ->
        // -> then in background of the JVM, DAEMON Thread are run
    }
}
