package Challenges;

import java.util.Scanner;

public class Challenge54 {
        // Here main method is static , we csn directly write className and can call main without creating object ;
        static void main() {
            Scanner input = new Scanner(System.in);
            System.out.println("Welcome to Number Even Odd  Checker:");
            System.out.println("Enter your number");
            int a = input.nextInt();
            String var = (a%2==0) ? "Number is even" : "Number is Odd";
            System.out.println(var);
        }
}
