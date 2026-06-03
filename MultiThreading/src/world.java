// extends Thread

//public class world extends Thread{
//    @Override
//    public void run(){
//
//        for (; ; ) {
//            System.out.println("World, Thread name: "+ Thread.currentThread().getName());
//        }
//    }
//}

// implements Runnable interface

public class world implements Runnable{
    @Override
    public void run(){

        for (int i = 0; i < 300 ; i++) {
            System.out.println("World, Thread name: "+ Thread.currentThread().getName());
        }
    }
}
