package Challenges;

import java.util.Scanner;

public class Challenge13 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter principal amount:");
        double principal = input.nextDouble();
        System.out.println("Enter the years of interest");
        double Time  = input.nextDouble();
        System.out.println("Enter rate of interest");
        double rate = input.nextDouble();
        double Compound_interest = principal*Math.pow((1 +rate/100),Time);
        System.out.println("Your Compound interest is :"+Compound_interest);
    }
}
