// creating the enum which is string some status.

import java.util.stream.Stream;

enum Status{
    Running , Failed, Pending, Success;
    /* 0         1       2         3 */
}
public class Enum_withCondition {
    static void main() {
        Status s = Status.Pending;

        switch (s){
            case Running -> System.out.println("All Good");
            case Failed -> System.out.println("Try Again");
            case Pending -> System.out.println("Pleas Wait");
            default -> System.out.println("Done");

        }

//        if(s == Status.Running){
//            System.out.println("All Good");
//        } else if(s == Status.Failed){
//            System.out.println("Try Again");
//        }else if(s == Status.Pending){
//            System.out.println("Pleas Wait");
//        }else {
//            System.out.println("Done");
//        }
    }
}
