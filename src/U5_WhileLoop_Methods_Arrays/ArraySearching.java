package U5_WhileLoop_Methods_Arrays;

import java.util.Scanner;

public class ArraySearching {
    static void main() {
        Scanner input = new Scanner(System.in);
        int[] arr = {3,6, 89, 7, 90, 6, 2, 1};
        System.out.println("Welcome To Searching in Array :");
        System.out.println("Enter number to search");
         int num = input.nextInt();
         boolean found = isNeed(arr, num);
         if (found){
             System.out.println("Your number was found in array :");
         }else{
             System.out.println("Your number not founded");
         }
    }
    public static boolean isNeed(int[] arr , int num) {
        int
                index = 0;
        while (index < arr.length) {
            if (arr[index] == num)
                return true;
            index++;
        }
        return false;
    }



}
