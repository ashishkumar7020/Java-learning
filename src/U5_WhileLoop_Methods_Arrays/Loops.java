package U5_WhileLoop_Methods_Arrays;

import java.util.Scanner;

public class Loops {
    static void main() {


      int num= 1;  // initialization
      while(num <= 10){  // condition
          System.out.println(num);  // body of the loop
          num++ ;  // updating the condition
      }

      int count=500;
      while(count >=200){
          System.out.println(count);
          count-- ;
      }

    Scanner input = new Scanner(System.in);
    int i=0;
    while(i<5){
        int inp = input.nextInt();
        System.out.println("Number is :"  + inp);
        i++;
    }


    }
}
