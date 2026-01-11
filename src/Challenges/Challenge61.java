package Challenges;

import java.util.Scanner;

public class Challenge61 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("\n\n\n\nWelcome To Multiplication Table Printing :");
        System.out.println("Enter the number");
        int num = input.nextInt();
        Printing(num);

    }
    public static void Printing(int num){
        for(int i=0; i<=10 ;i++){
            System.out.println(num+" * "+i+" = "+(num*i));
        }
    }
}
