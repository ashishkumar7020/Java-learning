package U7_ControlStatements_Math_String.Switch;

import java.util.Scanner;

public class Switch_Case2 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Switch Case: Day of the Week detector");
        System.out.println("Enter your day in number: ");
        int day = input.nextInt();

        String output = switch(day){
            case 1 ->  "Monday";
            case 2 ->  "Tuesday";
            case 3 ->  "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Enter a valid day";
        };
        System.out.println("Day is "+output);
    }
}
