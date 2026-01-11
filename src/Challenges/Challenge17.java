package Challenges;

import java.util.Scanner;

public class Challenge17 {
    static void main() {
        System.out.println("Welcome to greater number checker");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number:");
        int first = input.nextInt();
        System.out.println("Enter second number");
        int second= input.nextInt();
        System.out.println("Enter third  number");
        int three= input.nextInt();
        if(first >= second && first >= three){   /* short circuit condition  --  when first is true only then we check the next condition otherwise if first is false then no need to check the other condition */
            System.out.println("Number "+first+" is greater among all");
        }else if( second >=three){
            System.out.println("Number "+second+" is greatest among all");
        }else{
            System.out.println("Number "+three+" is greatest among all");
        }

    }

}
