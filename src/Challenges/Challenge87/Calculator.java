package Challenges.Challenge87;

import java.util.Scanner;

public class Calculator {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome To Calculator");
        System.out.println("Enter first number");
        int first = input.nextInt();
        System.out.println("Enter Second number");
        int second = input.nextInt();

        try {
            int result = first / second;
            System.out.printf("Result is %d",result);
        }catch (ArithmeticException e) {
            if (e.getMessage().equals("/ by zero")) {
                System.out.println("divide by zero ");
            } else {
                throw e;
            }
        }finally {
            System.out.println("\nEND");
        }
    }
}
