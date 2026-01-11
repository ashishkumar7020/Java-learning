package U7_ControlStatements_Math_String.Switch;

import java.util.Scanner;

public class Switch_Case1 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Switch Case: Day of the Week detector");
        System.out.println("Enter your day in number: ");
        int day = input.nextInt();

        switch(day){
            case 1 :
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3 :
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Enter a valid day");
                break;

        }

    }
}
