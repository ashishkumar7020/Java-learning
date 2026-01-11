package Challenges.Challenge82;

public class TestArray {

    static void main() {
    ArrayOperation arr = new ArrayOperation(new int[] {1,3,5,9});

   ArrayOperation.Statistics statistics = arr.new Statistics();
        System.out.println(statistics.mean());


    }
}
