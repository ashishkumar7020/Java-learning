package Challenges;

import java.util.Scanner;

public class Challenge56{
    // Here main method is static , we csn directly write className and can call main without creating object ;

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Student Score::");
        System.out.println("Enter your marks");
        int marks = input.nextInt();
       String category = (marks>80)?"High":((marks>50)?"Moderate":"Low");
        System.out.println("Your Category is "+category);
    }


    }
