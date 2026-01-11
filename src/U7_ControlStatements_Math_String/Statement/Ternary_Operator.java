package U7_ControlStatements_Math_String.Statement;

import java.util.Scanner;

public class Ternary_Operator {
    // Here main method is static , we csn directly write className and can call main without creating object ;
      static void main() {
        Scanner input = new Scanner(System.in);
          System.out.println("Welcome to Number Checker:");
          System.out.println("Enter first number");
          int a = input.nextInt();
          System.out.println("Enter second number");
          int b = input.nextInt();
             int greaterNumber = (a > b) ? a : b;
//           if (a>b){
//               greaterNumber=a;
//           }else{
//               greaterNumber=b;
//           }
          System.out.println(greaterNumber+" is the greatest number");



    }
}
