package Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCounter {
    private int count = 0;

    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private final Lock readLock = lock.readLock();
    private final Lock writeLock = lock.writeLock();

    public void increment(){
        writeLock.lock();
        try{
            count++;
//            Thread.sleep(50);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
        } finally {
            writeLock.unlock();
        }
    }

    public int getCount(){
        readLock.lock();
        try{
            return count;
        }
        finally {
            readLock.unlock();
        }
    }
    
    
    static void main() throws InterruptedException {
        ReadWriteCounter counter = new ReadWriteCounter();

        Runnable readTack = new Runnable() {
            @Override
            public void run() {
                for(int i = 0; i < 5; i++){
                    System.out.println(Thread.currentThread().getName()+" Read "+ counter.getCount());
                }
            }
        };

        Runnable writeTack = new Runnable() {
            @Override
            public void run() {
                for(int i = 0; i < 5; i++){
                    counter.increment();
                    System.out.println(Thread.currentThread().getName() + " increment ");
                }
            }
        };

        Thread writeThread = new Thread(writeTack);
        Thread readerThread1 = new Thread(readTack);
        Thread readerThread2 = new Thread(readTack);

        writeThread.start();
        readerThread1.start();
        readerThread2.start();

        writeThread.join();
        readerThread1.join();
        readerThread2.join();
    }
}
