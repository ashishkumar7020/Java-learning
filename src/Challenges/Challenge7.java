package Challenges;

import java.util.Scanner;

public class Challenge7 {
    static void main() {

        // first method
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the two numbers");
        int one= input.nextInt();
        int two = input.nextInt();
        System.out.println("Two numbers are "+ one + "and"+ two);
        int temp = one;
           one=two;
           two =temp;
        System.out.println("Two numbers are "+ one + "and"+ two);

        // second method
        System.out.println("Enter the two numbers");
        int  three= input.nextInt();
        int four= input.nextInt();
        System.out.println("Two numbers are "+ three + "and"+four);
         three = three+four;
         four= three-four;
          three=three-four;
        System.out.println("Two numbers are "+ three+ "and"+ four);

    }
}
