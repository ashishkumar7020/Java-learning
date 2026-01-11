package Challenges;

import java.util.Scanner;

public class Challenge44 {
    static void main() {
        System.out.println("Welcome to deleting an element in array:");
        int[] arr= PublicArrayUtility.inputArray();
        Scanner input = new Scanner(System.in);
        System.out.println("Enter element you want to delete :");
         int ele =input.nextInt();
        int[] DeleteArr = Delete(arr,ele);
        System.out.println("here is your updated array");
        PublicArrayUtility.Display(DeleteArr);
    }
    public static int[] Delete(int[] arr , int num ){
     int occ = Challenge41.NoOfOccurrence(arr, num);
     if (occ == 0 ){
         return arr;
     }
     int newSize = arr.length - occ ;
     int[] newArr = new int[newSize];
      int i=0, j=0;
      while(i < arr.length){
          if (arr[i] != num){
              newArr[j]=arr[i];
              j++;
          }
          i++;
      }
     return  newArr;
    }
}
