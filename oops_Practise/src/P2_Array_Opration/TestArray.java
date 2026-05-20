package P2_Array_Opration;

public class TestArray {
    static void main() {
        arrayOperations opr = new arrayOperations(new int[]{1,2,5,9,3});
        arrayOperations.Statistics statistics = opr.new Statistics();

        System.out.println(statistics.mean());
    }
}
