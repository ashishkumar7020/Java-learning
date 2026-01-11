package U7_ControlStatements_Math_String.loop;

import java.util.Scanner;

public class Do_While_Loop {
    static void main() {
        Scanner input = new Scanner(System.in);
//        System.out.println("Please Enter your age :");
//        int age= input.nextInt();
//        while(age< 0|| age>100){
//            System.out.println("Please Enter your  age");
//            age = input.nextInt();
//        }
//        System.out.println("Your age is :"+age);
//
//
        int age;
        do {
            System.out.println("Please Enter your age :");
            age = input.nextInt();
        } while (age < 0 || age > 100);
        System.out.println("Your age is :" + age);

    }
}
