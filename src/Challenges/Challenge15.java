package Challenges;

import java.util.Scanner;

public class Challenge15 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to check number:\n\n\n");
        System.out.println("Enter number:");
        int number = input.nextInt();
        if(number>0){
            System.out.println("Number is positive");
        }else if(number==0){
            System.out.println("Number is zero");
        }else {
            System.out.println("Number is Negative");
        }
    }
}
