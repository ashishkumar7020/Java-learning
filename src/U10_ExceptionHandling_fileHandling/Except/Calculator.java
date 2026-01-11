package U10_ExceptionHandling_fileHandling.Except;

import java.util.Scanner;

public class Calculator {

    static void main() {
        a();

    }

    private static void a(){
        b();
    }

    private static void b (){
       c();
    }

    private static void c(){
        d();
    }

    private static void d(){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Division Calculator");
        System.out.println("Please enter your two number");
        int a = input.nextInt();
        int b = input.nextInt();
        int res;

        try {
            int[] ab = new int[4];
            System.out.printf("Result is %d ", ab[6]);
            ab[6] = a / b;
            System.out.printf("Result is %d", ab[6]);
        } catch (ArithmeticException e) {
            System.out.printf("  %s , Enter valid Values : ", e.getMessage());
        }  /* catch (ArrayIndexOutOfBoundsException i) {
            System.out.println("Array index out of bound :");
        } */catch (Throwable th){
            System.out.printf("General exception :\n");
            throw  th ;
        } finally {
            System.out.println("End");
        }
    }
}
