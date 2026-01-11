package Challenges;

import java.util.Scanner;

public class Challenge34 {
    static void main() {
       // WAP  to computes number is prime or not ;
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to PRIME CHECKER : ");
        System.out.println("Enter your number");
        int num = input.nextInt();
       boolean IsPrime=  IsPrime(num);
       if (IsPrime){
           System.out.println("Your number is prime");
       }else{
           System.out.println("Your number is not prime");
       }
    }
    public static boolean IsPrime(int num) {
        int prime = 1;
        int i = 2;
        while (i < num) {
            if (num % i == 0)
                return false;
            i++;
        }
        return true;
    }
}