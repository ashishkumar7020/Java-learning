package Challenges;

import java.util.Scanner;

public class Challenge48 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to 2D Array Search :");
        int[][] numArr = PublicArrayUtility.input2DArray();
        System.out.println("Enter number you want to search :");
        int num = input.nextInt();
        boolean Search= Search(numArr, num);
        if (Search){
            System.out.println("Element is found");
        }else{
            System.out.println("Element is not found");
        }
    }
    public static boolean Search(int[][] numArr , int num){
        int i=0;
        while(i< numArr.length){
            int j=0;
            while (j< numArr[i].length){
                if (numArr[i][j] == num)
                    return true;
                j++;
            }
            i++;
        }
    return false;
    }



}
