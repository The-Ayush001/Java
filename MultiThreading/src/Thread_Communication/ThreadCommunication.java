package Thread_Communication;

class ShareResource{
    private int data;
    private boolean hasData;

    public synchronized void produce(int value){
        while (hasData){
            try{
                wait();
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        data = value;
        hasData = true;
        System.out.println("Produced " + data);
        notify();
    }
    public synchronized int consume(){
        while (!hasData){
            try{
                wait();
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        hasData = false;
        System.out.println("Consumer "+ data);
        notify();
        return data;
    }
}

class Producer implements Runnable{
    private ShareResource resource;

    public Producer(ShareResource resource){
        this.resource = resource;
    }
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            resource.produce(i);
        }
    }
}

class Consumer implements Runnable{
    private  ShareResource resource;
    public Consumer(ShareResource resource){
        this.resource=resource;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int value = resource.consume();
        }
    }
}

public class ThreadCommunication {
    static void main() {
        ShareResource resource = new ShareResource();

        Thread produceThread = new Thread(new Producer(resource));
        Thread consumerThread = new Thread(new Consumer(resource));

        produceThread.start();
        consumerThread.start();
    }
}
