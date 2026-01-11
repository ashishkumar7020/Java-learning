package Challenges;

import java.util.Scanner;

public class Challenge64 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Occurrence Checker:");
        int[] array = PublicArrayUtility.inputArray();
        System.out.println("Enter the number :");
        int ele = input.nextInt();
        int occ =  Occurrence(array, ele);
        System.out.println("Number of Occurrence of "+ele+" is "+occ);
    }
    public static int Occurrence(int[] array,int ele){
        int count =0;
        for(int num : array){
            if (num == ele){
                count++;
            }
        }
        return count;
    }
}
