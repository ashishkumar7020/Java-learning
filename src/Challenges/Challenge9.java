package Challenges;

import java.util.Scanner;

public class Challenge9 {
    static void main() {
        System.out.println("Enter first floating number :");
        Scanner input = new Scanner(System.in);
        float  a= input.nextFloat();
        System.out.println("Enter second floating number:");
        float b= input.nextFloat();
        float c= a*b;
        System.out.println("Multiplication of number :"+c);

    }
}
