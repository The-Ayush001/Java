package P2_Array_Opration;

public class arrayOperations {
    private int[] numbers;

    arrayOperations(int[] number){
        this.numbers = number;
    }

    public class Statistics{
        double mean(){
            double sum = 0;
            for(int number : numbers){
                sum += number;
            }
            return sum / numbers.length;
        }

        double median() {
            return 0;
        }
    }
}
