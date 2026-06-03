public class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println("Running State,  run method ");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() throws Exception{
        MyThread t1 = new MyThread();
        System.out.println(t1.getState() + " State, Name:-" + t1.getName());

        t1.start();
        System.out.println(t1.getState() + " State, Name:-" + t1.getName());

        t1.sleep(1000); // when the Thread is sleep the run method execute
        System.out.println(t1.getState());

        t1.join();
        System.out.println("t1.join()");
        System.out.println(t1.getState());



    }
}
