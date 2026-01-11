package U4_Operator_ifelse_NumberSystem;

import java.util.Scanner;

public class Logical_Operator {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Ticket Discount Calculator:");
        System.out.println("Please your age");
        int age = input.nextInt();
        System.out.println("Are you a female?(true/false):");
        boolean isfemale = input.nextBoolean();
        if(age<5){
            System.out.println("You got 75% discount");
        }else if(isfemale){
            System.out.println("You got 60% discount ");
        }else if(age>60 && !isfemale){
            System.out.println("You got no discount");
        }


    }
}
