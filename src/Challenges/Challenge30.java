package Challenges;

import java.util.Scanner;

public class Challenge30 {
    static void main() {
        // WAP to calculate the factorial of a given number
        System.out.println("Welcome To SUM Calculator:");
        System.out.println("Enter number");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        long fact = factorial(num);
        System.out.println("factorial of a number is :"+fact);

    }

    public static long factorial(int num){
        if (num==0 || num == 1)
            return 1;
        int i = 2;
        long  facto =1;
           while(i <= num){
               facto *= i;
               i++;
           }
        return facto ;
    }
}
