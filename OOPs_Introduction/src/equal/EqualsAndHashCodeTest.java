package equal;

public class EqualsAndHashCodeTest {
    static void main() {
        Person person1 = new Person("Ayush",20, "001");
        Person person2 = new Person("Ayush",20, "001");

        if(person1.equals (person2)){
            System.out.println("Equal");
        }else{
            System.out.println("Not equal");
        }
        System.out.println(person1.toString());
    }

//    NESTED CLASS: Classes defined within another class, divided into static(static nested classed) and non-static(inner classes).
//    STATIC NESTED CLASSES: Act as static members of the outer class; can access outer class's static members but not its non-static members.
//    INNER CLASSES: Associated with an instance of the outer class; can access all members of the outer class, including private ones.
//    LOCAL and: Local inner classes are defined within a block (like a method) and are not visible outside it.
//    ANONYMOUS INNER CLASSES: Anonymous inner classes are nameless and used for single-use implementation.
//    USE CASES: Useful for logically grouping classes, improving encapsulation,and enhancing code readability.
}
