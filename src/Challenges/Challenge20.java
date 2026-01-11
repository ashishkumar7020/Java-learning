package Challenges;

import java.util.Scanner;

public class Challenge20 {
    static void main() {
        System.out.println("Welcome to Age Calculator");
        System.out.println("Enter your age:");
        Scanner input= new Scanner(System.in);
        int age= input.nextInt();
        if (age >=65 ){
            System.out.println("You are a senior Citizen");
        }else if( age>= 20){
            System.out.println("You are an adult");
        } else if (age >= 13) {
            System.out.println("You are a teenager");
        }else{
            System.out.println("You are Child");
        }

    }





}
