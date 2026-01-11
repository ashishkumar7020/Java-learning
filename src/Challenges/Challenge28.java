package Challenges;

import java.util.Scanner;

public class Challenge28 {
    static void main() {
        // WAP to print multiplication table of a number
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to ODD Even ");
        System.out.println("Enter your number");
        int num = input.nextInt();
        PrintingTable(num);
    }
    public static void PrintingTable(int num){
        int i=0;
        while(i<=10){
            System.out.println(num+" * "+i+" = "+(num*i));
            i++;
        }
    }

}
