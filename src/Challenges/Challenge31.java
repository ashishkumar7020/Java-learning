package Challenges;

import java.util.Scanner;

public class Challenge31 {
    static void main() {
// WAP to computes Sum Of digits of a number;
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to SUM Of DIGITS : ");
        System.out.println("Enter your number");
        int num = input.nextInt();
         int sum = SumOfDigits(num);
        System.out.println("Sum of digits is :"+sum);
       }

    public static int SumOfDigits(int num){
        int sum=0;
        while(num >0){
             sum = sum + ( num % 10  );
             num =num/10;
        }
        return sum;
    }
}
