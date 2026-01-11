package Challenges;

import java.util.Scanner;

public class Challenge40 {
    static void main() {
        System.out.println("Welcome to Array Traversal add and average ::");
      int[] numArray = PublicArrayUtility.inputArray();
      long sum = sum(numArray);
      double Avg =Avg(numArray);
        System.out.println("Sum of numbers is :"+sum);
        System.out.println("Average of numbers is :"+Avg);
    }
    public static long sum(int[] array){
        int i=0;
        long sum=0;
        while(i < array.length){
            sum += array[i];
            i++;
        }
        return sum;
    }

    public static double Avg(int[] array){
        long sum =sum(array);
        return (double)(sum / array.length);

    }

}
