package Challenges;

public class Challenge66 {
    static void main() {
        System.out.println("Welcome to adding number : Only Positive ");
        int[] numArr = PublicArrayUtility.inputArray();

        int sum=0;
        for(int num : numArr){
            if (num<0)
                continue;
            sum += num;
        }
        System.out.println("Sum of number is "+ sum);
    }
}
