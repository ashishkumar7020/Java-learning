package Challenges;

import java.util.Scanner;

public class Challenge14 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your temperature in fahrenheit:");
        double fah= input.nextDouble();
        double cel =  (fah-32) * 5.0f /9.0f ;
        System.out.println("Your temperature in celsius is :"+cel);

    }
}
