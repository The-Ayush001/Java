package Thread_Method;// start, run, sleep, join, setPriority, interrupt

public class MyThread_setPriority extends Thread {

//    set the thread name: Constructure
    public MyThread_setPriority(String name){
        super(name);
    }

    @Override
    public void run() {
//        setpriority method call.
        for (int i = 1; i < 5; i++) {
            System.out.println(Thread.currentThread().getName()+ ", Priority: "+ Thread.currentThread().getPriority()+", Count: "+i);

            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println();
        }
    }

    static void main() {
        Thread_Method.MyThread_setPriority l = new MyThread_setPriority("ThreadName_Low");
        MyThread_setPriority m = new MyThread_setPriority("ThreadName_Medium");
        MyThread_setPriority h = new MyThread_setPriority("ThreadName_High");

        // set priority
        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        h.setPriority(Thread.MAX_PRIORITY);

        //start
        l.start();
        m.start();
        h.start();
    }


}
