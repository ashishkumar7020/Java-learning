package U3_variable_datatype_input;

import java.util.Scanner;

public class UserInput {
    static void main() {
        Scanner input= new Scanner(System.in);
        System.out.println("Please Enter your name");
        String name=input.nextLine();
        System.out.println("Good morning"+name);
        System.out.println(name+",Please Tell your age: ");
        int age=input.nextInt();
        System.out.println("Your age is :"+age);


    }

}
