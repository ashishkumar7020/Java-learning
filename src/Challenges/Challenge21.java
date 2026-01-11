package Challenges;


import java.util.Scanner;

public class Challenge21 {
    static void main() {
        System.out.println("Welcome to Bitwise Checker:");
        System.out.println("Enter the first number: ");
        Scanner input = new Scanner(System.in);
        int first= input.nextInt();
        System.out.println("Enter second number");
        int second = input.nextInt();
        int third = first & second ;
        System.out.println("Bitwise Operation : " +third);
    }
}
