package Challenges;

import java.util.Objects;
import java.util.Scanner;

public class Challenge65 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Exit on Exit:");
       while(true){
           System.out.println("Enter the command :");
           String command = input.next();
           if (command.equalsIgnoreCase("exit")){
               break;
           }
        }
        System.out.println("You have successfully exited :");


    }

}
