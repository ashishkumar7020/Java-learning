package U4_Operator_ifelse_NumberSystem;

import java.util.Scanner;

public class Shorthand_Operator {
    static void main() {
        int a = 5;
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        a = a + x;
        //    a+=x;
        System.out.println(a);
        int y = input.nextInt();
        a = a + y;
        //    a-=y;
        System.out.println(a);
        int z = input.nextInt();
        a = a + z;
        //    a*=z;
        System.out.println(a);
        int w = input.nextInt();
        a = a + w;
        //   a/=w;
        System.out.println(a);
    }
}