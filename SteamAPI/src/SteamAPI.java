import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;


public class SteamAPI {
    static void main() {
        List<Integer> nums = Arrays.asList(4, 5, 3, 2, 6);

//        Stream<Integer> s1 = nums.stream(); // get the value of array
//        Stream<Integer> s2 = s1.filter(n -> n % 2 == 0); // for get even no.
//        Stream<Integer> s3 = s2.map(n -> n * 2); // for multp 2 in even no.
//
//        int sum = s3.reduce(0, (c,e) -> c + e); // return the single value (even no are multp by 2 and add it).

//        s1.forEach(n -> System.out.println(n));
//        s2.forEach(n -> System.out.println(n));
//        s3.forEach(n -> System.out.println(n));

        // all Stream are writer in single line.
        int sum = nums.stream()
                .filter(n -> n%2 == 0)
                .map(n -> n * 2)
                .reduce(0, (c,e) -> c+e);
        System.out.println(sum);


        // for sort
        System.out.println("Stream sorting: ");
        Stream<Integer> sortedStem = nums.stream()
                .sorted();
        sortedStem.forEach(n -> System.out.println(n));


//        int sum = 0;
//        for(int n : nums){
//            if(n%2 == 0){ // for even no.
//                n = n*2;
//                sum += n;
//            }
//        }
//        System.out.println(sum);

    }
}
