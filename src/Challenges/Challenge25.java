package Challenges;

import java.util.Scanner;

public class Challenge25 {
    static void main() {
        System.out.println("Welcome to Bitwise Checker:");
        System.out.println("Enter the first number: ");
        Scanner input = new Scanner(System.in);
        int first= input.nextInt();
        int result =  first << 1 ;
        System.out.println("Bitwise Operation : " + result);
    }
}
