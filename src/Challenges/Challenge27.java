package Challenges;

import java.util.Scanner;

public class Challenge27 {
    static void main() {
  // WAP to check if given number is even or odd using bitwise operation
   Scanner input = new Scanner(System.in);
        System.out.println("Welcome to ODD Even ");
        System.out.println("Enter your number");
        int num = input.nextInt();

        if( (num & 1) == 1){
            System.out.println("Your number is odd");
        }else{
            System.out.println("Your number is even");
        }


    }
}
