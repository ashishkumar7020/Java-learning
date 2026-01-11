package Challenges;

import java.util.Scanner;

public class Challenge11 {
    static void main() {
        Scanner input= new Scanner(System.in);
        System.out.println("Please enter the no.:");
        double base =input.nextDouble();
        System.out.println("Please enter the no.");
        double height = input.nextDouble();
        double area= 0.5* base * height;
        System.out.println("Area of triangle is :"+area);
    }
}
