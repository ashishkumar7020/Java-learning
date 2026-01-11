package Challenges;

public class Challenge67 {
    static void main() {
        System.out.println("Welcome to Printing Even number :");
        int[] numArr= PublicArrayUtility.inputArray();

        for(int num : numArr){
            if (((num/2)*2)!= num)
                continue;
            System.out.print(num+" ");
        }
    }
    }
