package U7_ControlStatements_Math_String.Recursion;

import java.util.Scanner;;

public class Recursion {
    static void main() {
      Scanner input = new Scanner(System.in);
        System.out.println("Welcome to factorial Generator :");
        System.out.println("Please Enter your number");
        int num = input.nextInt();
        long  factorial1 = factorialIterator(num);
        long factorial2 = factorialRecursive(num);

        System.out.println("factorial of "+num+" is "+factorial1);
        System.out.println("factorial of "+num+" is "+factorial2);

    }
    public static long factorialIterator(int num){
        long result =1;
        for(int i=1;i<=num;i++){
            result*= i;
        }
        return result;
    }
    public static long factorialRecursive(int num){
        System.out.println("function called for :"+num);
        if (num==0 || num==1 )
          return 1;
      return num * factorialRecursive(num-1);
    }
}
