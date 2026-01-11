package Challenges;

import java.util.Scanner;

public class Challenge49 {
    static void main() {
        System.out.println("Welcome to 2D Array Sum and Average:");
        int[][] numArr = PublicArrayUtility.input2DArray();
        long sum = Sum(numArr);
        double Avg = Avg(numArr);
        System.out.println("Sum of 2D Array elements is "+sum);
        System.out.println("Average of 2D Array elements is "+Avg);
    }
    public static long Sum(int[][] numArr){
        int i=0;
        int sum =0;
        while(i< numArr.length){
            int j=0;
            while (j< numArr[i].length){
              sum += numArr[i][j];
                j++;
            }
            i++;
        }
        return sum ;
    }


    public static double Avg(int[][] numArr){
        if (numArr.length == 0){
            return 0;
        }
        int row = numArr.length;;
        int col = numArr[0].length;
        double size = row*col;
        return Sum(numArr)/size;
    }

}
