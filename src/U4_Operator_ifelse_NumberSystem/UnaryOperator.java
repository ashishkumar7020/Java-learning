package U4_Operator_ifelse_NumberSystem;

public class UnaryOperator {
    static void main() {

        // UNARY MINUS OPERATOR
        int x=5;
        int y=-x;
        int z=-y;
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);

        // post increment
        int a=5;
        a=a+1;
        System.out.println(a);
        a++;
        System.out.println(a);


     // pre increment
        a=9;
        a=a+1;
        System.out.println(a);
        ++a;
        System.out.println(a);

        System.out.println("NEW");
        // explanation
        int p =7;
        System.out.println(++p);
        System.out.println(p++);

       // pre  decrement
        int q=4;
        System.out.println(--q);
        System.out.println(q);

         // post decrement
        System.out.println(q--);
        System.out.println(q);


    }
}
