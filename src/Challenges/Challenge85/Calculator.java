package Challenges.Challenge85;

public class Calculator {

    public static int add(int a , int b){
        return a+b;
    }

    public static double add(double a , double b){
        return a+b;
    }

    public  static int add(int a , int b , int c ){
        return a+b+c;
    }

    static void main() {
        System.out.println(add(8,9));
        System.out.println(add(9.0, 8.7));
        System.out.println(add(4,6,7));
    }
}
