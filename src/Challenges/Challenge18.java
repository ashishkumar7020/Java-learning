package Challenges;

import java.util.Scanner;

public class Challenge18 {
    static void main() {
        // check whether year is leap year or not
      Scanner input = new Scanner(System.in);
        System.out.println("Welcome to leap year Checker:");
        System.out.println("Enter the year");
        int year= input.nextInt();
        if(year % 400 ==0  || year % 4 == 0 && year % 100 != 0){
            System.out.println("your year is a leap year");
        }else {
            System.out.println("Your year is not leap year");
        }

    }
}
