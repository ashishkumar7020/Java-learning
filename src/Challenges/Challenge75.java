package Challenges;

import java.util.Scanner;

public class Challenge75 {
    static void main() {
        String[] arr = new String[] {"This"," is",
                " the ","best", " video ",
                  "for", "Java"};


        StringBuilder Sb = new StringBuilder();
        for (String s : arr) {
            Sb.append(s).append(" ");
        }
        System.out.println(Sb);

    }
}
