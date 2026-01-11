package Challenges;

import java.util.Scanner;

public class Challenge35 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Reverse Of DIGITS : ");
        System.out.println("Enter your number");
        int num = input.nextInt();
        int reverse = ReverseNumber(num);
        System.out.println("Reverse of digits is :" + reverse);
    }

    public static int ReverseNumber(int num) {
        int newNum = 0;
        while (num > 0) {
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num = num / 10;
        }
        return newNum;
    }
}






