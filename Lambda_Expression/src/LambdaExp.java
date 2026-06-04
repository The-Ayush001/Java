import java.util.Arrays;
import java.util.List;

public class LambdaExp {
    static void main() {
        List<Integer> nums = Arrays.asList(4, 5, 3, 2, 6);

        // WORKING: Consumer is interface

//        Consumer<Integer> con = new Consumer<Integer>() {
//            @Override
//            public void accept(Integer n) {
//                System.out.println(n);
//            }
//        };
//        nums.forEach(con);

        // Lambda Expression:

        nums.forEach(n -> System.out.println(n));

    }
}
