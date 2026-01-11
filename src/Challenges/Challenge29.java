package Challenges;

import java.util.Scanner;

public class Challenge29 {
    static void main() {
        // WAP to add all odd numbers from 1 to specified number N
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to ODD Even ");
        System.out.println("Enter your number");
        int num = input.nextInt();
       int number = SumNumber(num);
        System.out.println("add is "+number);

    }
    public static int  SumNumber(int num){
        int i=1;
        int sum = 0;
        while(i<=num){
             sum = sum + i;
            i=i+2;
        }
        return sum;
    }

}
