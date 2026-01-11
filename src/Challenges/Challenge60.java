package Challenges;

import java.util.Scanner;

public class Challenge60 {
    static void main() {
        Scanner input = new Scanner(System.in);
        int num=5 ,guess;
        System.out.println("Welcome to Number Guessing Game :");
        do{
            System.out.println("Please , guess the number between 0 to 10  ");
             guess = input.nextInt();
        }while(num != guess);
        System.out.println("You guess it RIGHT !");
    }
}
