package Challenges;

public class Challenge50 {
    static void main() {
        System.out.println("Welcome to 2D Array Sum and Average:");
        int[][] numArr = PublicArrayUtility.input2DArray();
        long sum = SumOfDiagonal(numArr);
        System.out.println("Sum of 2D Array elements is "+sum);
         }
         public static long SumOfDiagonal(int[][] numArr){
             long leftSum= SumOfLeftDiagonal(numArr);
             long RightSum = SumOfRightDiagonal(numArr);
             long sum = leftSum + RightSum;
             if (numArr.length % 2 != 0){
                 int ind = numArr.length/2;
                 sum -= numArr[ind][ind];
             }
             return sum;
         }
         public static long SumOfLeftDiagonal(int[][] numArr){
              long sum =0;
              int i=0;
               while(i < numArr.length){
                   sum += numArr[i][i];
                   i++;
               }
               return sum ;
         }
         public static long SumOfRightDiagonal(int[][] numArr){
             int i=0;
             long sum =0;
             while(i< numArr.length){
                 int col = numArr.length-1-i;
                 sum +=  numArr[i][col];
                 i++;
             }
             return sum ;
         }


    }

