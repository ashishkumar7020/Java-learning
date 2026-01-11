package Challenges;

import java.util.Scanner;

public class Challenge55 {
    // Here main method is static , we csn directly write className and can call main without creating object ;
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Absolute Maker:");
        System.out.println("Enter your number");
        int a = input.nextInt();
        int result= a>=0 ? a: -a;
        System.out.println("Absolute Value of  "+a+ " is "+result );
    }
}
