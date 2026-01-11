package Challenges;

import java.util.Scanner;
//    for printing fibonacci series up to given number :
//public class Challenge36 {
//        static void main() {
//            Scanner input = new Scanner(System.in);
//            System.out.println("Welcome to Series : ");
//            System.out.println("Enter your number up to which series has to be printed");
//           int num= input.nextInt();
//            fibonacci(num);
//        }
//    public static void fibonacci(int num) {
//        System.out.println("Here is the required series :");
//         if (num <0 ) return ;
//        System.out.println("0 ");
//         if (num == 0) return ;
//        System.out.println("1 ");
//         int first = 0, second =1;
//         while(first + second <= num ){
//             int third = first + second ;
//             System.out.println(third +" ");
//             first = second;
//             second = third;
//         }
//    }

public class Challenge36{
    static void main() {
        Scanner input = new Scanner(System.in);
       System.out.println("Welcome to Series : ");
            System.out.println("Enter your nth to for series to be printed");
           int num= input.nextInt();
            fibonacci(num);
    }

    public static void fibonacci(int num){
        int first =0;
        int second = 1;
        for(int i=1; i<= num; i++){
            System.out.println(first+" ");
            int third = first+second;
            first= second;
            second = third;
        }


    }
}










