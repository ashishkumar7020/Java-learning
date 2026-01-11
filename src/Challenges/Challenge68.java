package Challenges;

import java.util.Scanner;

public class Challenge68 {
    static void main() {
        System.out.println("Welcome To Printing Fibonacci");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of elements to be printed");
        int count = input.nextInt();
        for (int i=1; i<= count;i++){
            System.out.print(fibonacci(i)+" ");
        }
    }
    public static int fibonacci(int pos){
        System.out.print(".");

        if (pos == 1){
          return 0;
      }
      if (pos ==2){
          return 1;
      }
      return fibonacci(pos-1)+fibonacci((pos-2));
    }
}
