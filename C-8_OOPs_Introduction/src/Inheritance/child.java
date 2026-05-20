package Inheritance;

public class child extends Parent{
    // constructure
    child(){
        System.out.println("Constructure");
    }
    void method1() {
        System.out.println("Child method 1");
    }
    void method2() {
        method1();
        System.out.println("Hello method 2");
        super.method1();
    }

    static void main() {
        child c = new child();
        c.method2();
    }
}
