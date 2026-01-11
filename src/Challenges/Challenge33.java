package Challenges;

import java.util.Scanner;

public class Challenge33 {
    static void main() {
        // WAP TO calculate GCD of two number ;
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to GCD  : ");
        System.out.println("Enter one number");
        int num1 = input.nextInt();
        System.out.println("Enter one number");
        int num2 = input.nextInt();
        int result =GCD(num1, num2);
        System.out.println("GCD is "+result);
    }
    public static int GCD(int num1, int num2){
       int gcd =1;
       int i=2;
       int least =least(num1, num2);
       while( i<= least){
           if (num1 % i == 0 && num2 % i == 0){
             gcd=i;
           }
         i++;
       }
       return gcd;
    }
    public static int least(int num1, int num2){
        if(num1 > num2){
            return num2;
        }else return num1;
    }
}
