package Challenges;

import java.util.Scanner;

public class Challenge37 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Armstrong number Checker :");
        System.out.println("Enter the number :");
        int num = input.nextInt();
        boolean arms = ArmstrongNumber(num);
        if (arms)
            System.out.println("Number is Armstrong number");
        else
            System.out.println("Number is not Armstrong number");
    }
    public static boolean ArmstrongNumber(int num){
        int digits=NumberOfDigits(num);
        int finalNUMBER =0;
        int numCopy = num;
        while(num >0){
          int lastdigit = num%10;
          num = num/10;
            finalNUMBER = finalNUMBER +power(lastdigit, digits);
        }
        return  finalNUMBER == numCopy;
    }
    public static int power(int num1, int num2){
           int result =1;
        for(int i=0; i < num2; i++){
            result *= num1;
        }
           return result;
    }

    public static int NumberOfDigits(int num){
        int digits = 0;
        while(num >0){
            digits ++;
            num = num/ 10;
        }
        return digits ;
    }

}
