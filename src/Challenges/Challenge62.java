package Challenges;

import java.util.Scanner;

public class Challenge62 {
    static void main() {
        // WAP  to computes number is prime or not ;
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to PRIME CHECKER : ");
        System.out.println("Enter your number");
        int num = input.nextInt();
        boolean IsPrime = IsPrime(num);
        if (IsPrime) {
            System.out.println("Your number is prime");
        } else {
            System.out.println("Your number is not prime");
        }
    }

    public static boolean IsPrime(int num) {
        int prime = 2;
        for(int i=2;i<num;i++){
            if (num % i == 0){
                return false;
            }
        }
        return true;
    }
}
