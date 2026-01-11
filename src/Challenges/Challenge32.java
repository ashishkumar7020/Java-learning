package Challenges;

import java.util.Scanner;

public class Challenge32 {

    static void main() {
        //WAP to find LeastCOMMON MULTIPLE (LCM) of two number;
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to LCM  : ");
        System.out.println("Enter one number");
        int num1 = input.nextInt();
        System.out.println("Enter one number");
        int num2 = input.nextInt();
        int result =LCM(num1, num2);
        System.out.println("LCM is "+result);
    }
  public static int LCM(int num1 , int num2){
        int i=1;
        while( i <= num2){
            int factor = num1 * i;
            if (factor % num2 == 0) {
                return factor;
            }
            i++;
        }
        return 0;
  }
}
