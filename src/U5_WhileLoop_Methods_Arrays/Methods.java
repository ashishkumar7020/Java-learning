package U5_WhileLoop_Methods_Arrays;


public class Methods {
    static void main() {
//        System.out.println("In main method");
//     greetingUser();
//        System.out.println("Method Calling Complete");
//        greetingUser();
//
           PrintingOne();
//        PrintingTwo();
//        PrintingThree();

    }

    public static void PrintingOne(){
//        System.out.println("*");
//        System.out.println("* *");
//        System.out.println("* * *");
//        System.out.println("* * * *");
//        System.out.println("* * * * *\n\n\n");


        int rows = 0;
        while(rows < 20 ){
            System.out.print("*");
            int i =0;
            while(i < rows){
                System.out.print(" *");
              i++;
            }
            System.out.println();
           rows++;
        }
    }











    public static void PrintingTwo(){
        System.out.println("*****");
        System.out.println("****");
        System.out.println("***");
        System.out.println("**");
        System.out.println("*\n\n\n");

    }










   public static void PrintingThree(){
       System.out.println("    *");
       System.out.println("   **");
       System.out.println("  ***");
       System.out.println(" ****");
       System.out.println("*****\n\n\n");
   }












    public static void greetingUser(){
        System.out.println("Good Morning everyone");
    }

}