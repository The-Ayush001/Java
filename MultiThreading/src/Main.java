class Main{
    static void main() {

//        extends Thread
//        world world = new world();
//        world.start();

//        implements Runnable interface
        world world = new world();  // NEW State
        Thread t1 = new Thread(world); // READY State
        t1.start();  // RUNNING State

        for (int i = 0; i < 300 ; i++) {

            System.out.println("Name of thread: "+Thread.currentThread().getName());
        }
    }
}