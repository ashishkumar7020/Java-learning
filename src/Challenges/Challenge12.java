package Challenges;

import java.util.Scanner;

public class Challenge12 {
    static void main() {
        Scanner input= new Scanner(System.in);
        System.out.println("Please enter Principal:");
        double principal =input.nextDouble();
        System.out.println("Please enter the  interest rate :");
        double rate =input.nextDouble();
        System.out.println("Please enter the years");
        double years = input.nextDouble();
        double simple_interest= (principal*rate*years)/100;
        System.out.println("Simple interest is :"+simple_interest+"interest");






        System.out.println();
    }
}
