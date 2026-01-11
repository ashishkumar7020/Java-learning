package Challenges;

import java.util.Scanner;

public class Challenge16 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Checker for odd even :");
        int number = input.nextInt();
        if( number % 2 == 0 ){
            System.out.println("Number is even");
        }else {
            System.out.println("Number is odd");
        }
    }
}
