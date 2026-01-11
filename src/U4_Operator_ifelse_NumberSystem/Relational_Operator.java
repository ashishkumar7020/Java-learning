package U4_Operator_ifelse_NumberSystem;

import java.util.Scanner;

public class Relational_Operator {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("WELCOME TO driving licence Portal:");
        System.out.println("Please enter your age:");
        int age= input.nextInt();
        if(age>=18){
            System.out.println("You are eligible to drive");
        }else{
            System.out.println("Beta, Cycle  chalao ");
        }
    }
}
