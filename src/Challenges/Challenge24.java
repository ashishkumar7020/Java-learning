package Challenges;

import java.util.Scanner;

public class Challenge24 {
    static void main() {
        System.out.println("Welcome to Bitwise Checker:");
        System.out.println("Enter the first number: ");
        Scanner input = new Scanner(System.in);
        int first= input.nextInt();
        int third = ~ first ;
        System.out.println("Bitwise Operation : " +third);
    }
}
