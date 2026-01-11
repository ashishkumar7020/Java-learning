package Challenges;

import java.util.Scanner;

public class Challenge38 {
        static void main() {
            Scanner input = new Scanner(System.in);
            System.out.println("Welcome to Palindrome Checker : ");
            System.out.println("Enter your number");
            int num = input.nextInt();
            boolean palindrome = Palindrome(num);
            if (palindrome) {
                System.out.println("Number is Palindrome");
            } else {
                System.out.println("Number is not Palindrome");
            }
        }

        public static boolean Palindrome(int num) {
            int newNum = 0;
            int newCopy = num;
            while (num > 0) {
                int digit = num % 10;
                newNum = newNum * 10 + digit;
                num = num / 10;
            }
            return newNum== newCopy ;
        }








    }

