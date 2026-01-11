package Challenges;

import java.util.Scanner;

public class Challenge59 {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome To Password Checker");
        String pass;
        do{
            System.out.println("Enter the Password :");
             pass  = input.next();
        }while(!isValidPassword(pass));
        System.out.println("Thanks for entering a valid password :");

    }

    public static boolean isValidPassword(String pass){
     return pass.length() >6;
    }

}
