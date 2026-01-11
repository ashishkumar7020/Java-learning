package U5_WhileLoop_Methods_Arrays;

import java.util.Scanner;

public class ArgumentsVSParameters {
    static void main() {
        greet();
        int first = asked();
        int second = asked();
        int sum = sum(first,second);  // parameter
        System.out.println("Sum is " + sum);
    }

    public static void greet() {
        System.out.println("Welcome To Calculator");
    }

    public static int asked() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number");
        return input.nextInt();

    }

    public static int sum(int first, int second) {
        return first + second;
    }
}

