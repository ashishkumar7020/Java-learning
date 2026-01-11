package Challenges;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Challenge95 {
    static void main() {

        Set< Character> uni = new HashSet<>();


        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter your string");
        String user = input.next();

        for (char c :user.toCharArray()){
            uni.add(c);
        }

        System.out.printf("Your String has %d unique character ",uni.size());

    }
}
