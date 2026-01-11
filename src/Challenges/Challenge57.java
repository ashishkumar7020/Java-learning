package Challenges;

import java.util.Scanner;

public class Challenge57 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Switch Case: Month of Year  detector");
        System.out.println("Enter your month in number: ");
        int month = input.nextInt();

        String output = switch(month){
            case 1 ->  "January";
            case 2 ->  "February";
            case 3 ->  "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9-> "September";
            case 10-> "October";
            case 11-> "November";
            case 12-> "December";
            default -> "Enter a valid month";
        };
        System.out.println("Month is "+output);
    }
}
