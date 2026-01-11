
package U4_Operator_ifelse_NumberSystem;

import java.util.Scanner;

public class Arithmetic_Operator {
    static void main() {
        System.out.println("Calculator :");
        Scanner input= new Scanner(System.in);
        int a= input.nextInt();
        int b= input.nextInt();
        int sum=a+b;
        System.out.println("Sum of two numbers  :"+ sum);
        int sub=a-b;
        System.out.println("Subtraction of two numbers"+ sub);
        int mul= a*b;
        System.out.println("Multiplication of two numbers"+ mul);
        int div=a/b;
        System.out.println("Division of two numbers"+ div);
        int mod =a%b;  // modulus operator can be applied to only integer value not to floating value
        System.out.println("Modulus of two numbers"+ mod);

        double x=10;
        double y=16;
        System.out.println(x+y);
        System.out.println(x-y);
        System.out.println(x*y);
        System.out.println(x/y);


    }
}
