package Challenges;

import java.util.Scanner;

public class Challenge41 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome To Array Occurrences\n");
        int[] numArr = PublicArrayUtility.inputArray();
        System.out.println("Now Enter the number you want to find:");
        int num = input.nextInt();
        int Occurrence = NoOfOccurrence(numArr, num);
        System.out.println("Number of Occurrence of "+num +" is "+Occurrence);
    }
    public static int NoOfOccurrence(int[] numArray, int num){
     int occ =0;
     int i=0;
     while(i < numArray.length){
         if (numArray[i] == num)
             occ++;
         i++;
     }
     return occ;
    }

}
