package LambdaMethod;

public class Main {
    static void main() {
        Student engStudent = new Student() {
            @Override
            public String getBio(String name) {
                return name +" is Engineering Student! ";
            }
        };

        String bio = engStudent.getBio("Ayush");
        System.out.println(bio);

        // converting into lambda expression

        System.out.println("Lambda expression");
        Student EngStudent1 = name -> {
            return name + " is Engineering Student! ";
        };

        String Bio1 = EngStudent1.getBio("Ayush");
        System.out.println(Bio1);
    }
}
