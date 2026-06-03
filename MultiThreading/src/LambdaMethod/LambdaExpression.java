package LambdaMethod;

public class LambdaExpression {
    static void main() {

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Ayush (Normal Expression)");
            }
        };

        // converting into Lambda expression
        Runnable runnable1 = () ->{
            System.out.println("Ayush (Lambda Expression)");
        };

        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable1);

        t1.start();
        t2.start();

    }
}
