package Challenges;

import java.util.Scanner;

public class Challenge10 {
    static void main() {
        Scanner input= new Scanner(System.in);
        System.out.println("Please enter the no.:");
        double one=input.nextDouble();
        System.out.println("Please enter the no.");
        double second = input.nextDouble();
        System.out.println("Please enter the no.:");
        double three=input.nextDouble();
        System.out.println("Please enter the no.");
        double  four = input.nextDouble();
        double perimeter = one+second+three+four;
        System.out.println("Perimeter is :"+perimeter+" cm");
    }
}
