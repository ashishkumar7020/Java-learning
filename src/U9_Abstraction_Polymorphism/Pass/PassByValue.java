package U9_Abstraction_Polymorphism.Pass;

public class PassByValue {

    static void main() {
        int x =5;
        int y =10;

          int add = 5+10;
        System.out.printf(" x = %d , y =  %d , y=  %d \n ", x, y, add);
         int new_add= add(5,10);
        System.out.printf(" x = %d , y =  %d , y=  %d \n", x, y, add);

    }

    public static int add(int a , int b){
           a=a+1;
           b=b+1;
           int add = a+b;
        System.out.printf(" x = %d , y =  %d , y=  %d \n", a, b, add);

        return a+b;
    }
}
