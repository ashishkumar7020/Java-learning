package Challenges;

import java.util.Scanner;

public class Challenge53 {
    // Here main method is static , we csn directly write className and can call main without creating object ;
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Number Checker:");
        System.out.println("Enter first number");
        int a = input.nextInt();
        System.out.println("Enter second number");
        int b = input.nextInt();
        int smallestNumber = (a < b) ? a : b;
        System.out.println(smallestNumber + " is the smallest number");
    }
}
