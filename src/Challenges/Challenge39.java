package Challenges;

import java.util.Scanner;

public class Challenge39 {
    static void main() {
     Scanner input = new Scanner(System.in);
        System.out.println("We are here to print pattern :");
        System.out.println("Please , enter number of rows :");
     int row = input.nextInt();
     printfirstPattern(row);
      printSecondPattern(row);
      printThirdPattern(row);
    }
       public static void printfirstPattern(int maxrows) {
           System.out.println("Here , is Pyramid :");
           int rows = 0;
           while (rows < maxrows) {
               System.out.print("*");
               int i = 0;
               while (i < rows) {
                   System.out.print(" *");
                   i++;
               }
               System.out.println();
               rows++;
           }

       }
    public static void printSecondPattern(int maxrows) {
        System.out.println("Here , is Reverse Right Pyramid :"); int rows = maxrows;
        while (rows > 0) {
            System.out.print("*");
            int i = 0;
            while (i < rows) {
                System.out.print(" *");
                i++;
            }
            System.out.println();
            rows--;
        }

    }
    public static void printThirdPattern(int maxrows) {
        System.out.println("Here , is Reverse Left Pyramid  :");
        int rows = maxrows;
        while (rows > 0) {
            // this loop prints spaces ;
            int j = 0;
            while(j < (rows-1)){
                System.out.println("  ");
                j++;
            }
            // this loop prints stars ;
            int i=0;
            while (i <= (maxrows-rows)) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }

    }

}
