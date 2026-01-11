package Challenges;

import java.util.Scanner;

public class Challenge8 {
    static void main() {
     // we have done all this
        Scanner input= new Scanner(System.in);
        System.out.println("Please enter the no.:");
        int one=input.nextInt();
        System.out.println("Please enter the no.");
        int second = input.nextInt();

        int  add=one+second;
        int  sub=one-second;
        int  mul=one*second;
        int  div=one/second;
        int  mod=one%second;


        System.out.println("Addition:"+add);
        System.out.println("Subtraction:"+sub);
        System.out.println("Multipliation"+mul);
        System.out.println("Division:"+div);
        System.out.println("Modulus:"+mod);


    }
}
