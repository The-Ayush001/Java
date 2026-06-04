 import java.util.stream.Stream;

 // creating the enum which is string some status.
 enum Status1{
    Running , Failed, Pending, Success;
     /* 0         1       2         3 */
}

public class Main {
    static void main() {

        Status1 s = Status1.Running;
        System.out.println(s);
        System.out.println(s.ordinal());

        // all Status
        Status[] ss = Status.values();
        for(Status sta : ss){
            System.out.println(sta+ " : "+ sta.ordinal());
        }

    }
}
