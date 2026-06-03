package Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UnfairLockExample {

    // "new ReentrantLock(false)" is important line
    // for UnfairLock -->  false
    // for fairLock -->  true
    private final Lock unFairLock = new ReentrantLock(false);

    public void accessResource(){
        unFairLock.lock();
        try{
            System.out.println(Thread.currentThread().getName()+" acquired the lock.");
            Thread.sleep(1000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        finally {
            System.out.println(Thread.currentThread().getName()+" released the lock.");
            unFairLock.unlock();
        }
    }
    static void main() {
        UnfairLockExample example = new UnfairLockExample();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                example.accessResource();
            }
        };

        Thread t1 = new Thread(task, "Thread 1 ");
        Thread t2 = new Thread(task, "Thread 2 ");
        Thread t3 = new Thread(task, "Thread 3 ");

        t1.start();
        t2.start();
        t3.start();
    }
}
