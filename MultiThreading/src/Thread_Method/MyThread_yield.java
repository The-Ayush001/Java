package Thread_Method;

public class MyThread_yield extends  Thread{
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName()+" is running.");
            Thread.yield();

        }
    }

    static void main() {
        MyThread_yield t1 = new MyThread_yield();
        MyThread_yield t2 = new MyThread_yield();

        t1.start();
        t2.start();

//       printing without Thread.yield() method
//        Thread-0 is running.
//        Thread-0 is running.
//        Thread-0 is running.
//        Thread-0 is running.
//        Thread-0 is running.
//        Thread-1 is running.
//        Thread-1 is running.
//        Thread-1 is running.
//        Thread-1 is running.
//        Thread-1 is running.

//       printing with Thread.yield() method
//        Thread-0 is running.
//        Thread-0 is running.
//        Thread-1 is running.
//        Thread-1 is running.
//        Thread-0 is running.
//        Thread-0 is running.
//        Thread-1 is running.
//        Thread-1 is running.
//        Thread-0 is running.
//        Thread-1 is running.

    }
}
