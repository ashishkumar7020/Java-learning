package Challenges;

import java.util.Scanner;

public class Challenge58 { static void main() {
    Scanner input = new Scanner(System.in);
    System.out.println("Welcome to Switch Case: Calculator ");
    System.out.println("Enter your operation in number: ");
    System.out.println("Enter first number");
    int first = input.nextInt();
    System.out.println("Enter second number");
    int second = input.nextInt();
    System.out.println("Enter 1 for ADDITION \nEnter 2 for SUBTRACTION\nEnter 3 for MULTIPLICATION \nEnter 4 for DIVISION  ");
    int op= input.nextInt();

    switch(op){
        case 1 :
            System.out.println("Addition of two number :"+(first+second));
            break;
        case 2:
            System.out.println("Subtraction of two number :"+(first-second));
            break;
        case 3 :
            System.out.println("Multiplication of two number :"+(first*second));
            break;
        case 4:
            System.out.println("Division of two number :"+(first/second));
            break;
        default:
            System.out.println("Enter a valid choice");
            break;

    }
}
}
