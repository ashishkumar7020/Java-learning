package Challenges;

import java.util.Scanner;

public class Challenge19 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome To Grade Checker :");
        System.out.println("Enter Percentage to Check");
        double marks = input.nextDouble();
        if (marks >= 90) {
            System.out.println("You have got A grade ");
        } else if (marks >= 75) {
            System.out.println("You have got B grade");
        } else if (marks >= 60) {
            System.out.println("You have got C grade");
        } else if (marks >= 30) {
            System.out.println("You have got D grade");
        } else {
            System.out.println("You failed ");
        }
    }
}

