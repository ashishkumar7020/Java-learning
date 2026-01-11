package Challenges;

import java.util.Scanner;

public class Challenge63 {
    static void main() {
        System.out.println("Welcome To Maximum Checker:");
        Scanner input = new Scanner(System.in);
        int[] array= PublicArrayUtility.inputArray();
        Maximum(array);
    }
    public static void Maximum(int[] array){
        int max= Integer.MIN_VALUE;
        for(int num : array){
            if (num > max){
                max= num;
            }
        }
        System.out.println("Maximum number is "+max);
    }
}