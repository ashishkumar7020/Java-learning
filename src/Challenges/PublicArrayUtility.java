package Challenges;

import java.util.Scanner;

public class PublicArrayUtility {
    public static int[] inputArray() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        int size = input.nextInt();
        int[] nums = new int[size];
        int i = 0;
        while (i < size) {
            System.out.println("Please, Enter element number " + (i + 1) + ":");
            nums[i] = input.nextInt();
            i++;
        }
        return nums;
    }

    public static int[][] input2DArray() {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter number of rows:");
        int rows = input.nextInt();

        System.out.println("Enter number of columns:");
        int col = input.nextInt();

        int[][] Array2D = new int[rows][col];

        int i = 0;
        while (i < rows) {
            int j = 0;   // ✅ reset j for each row
            while (j < col) {
                System.out.print("Enter element at row " + (i + 1) + " column " + (j + 1)+": ");
                Array2D[i][j] = input.nextInt();
                j++;
            }
            i++;
        }

        return Array2D;
    }


    public static void Display(int[] arr) {


        int i = 0;
        while (i < arr.length) {
            System.out.print(arr[i] + " ");
            i++;
        }
    }


}
