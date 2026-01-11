package U11_Collections_Generics.varags;

public class VarArgs {
    static void main() {
        System.out.println(sum(3,6));
      //  System.out.println(sum (new int[] {4}));

        System.out.println(sum(5,6));
        System.out.println(sum(7,8, 9, 8));
    }


    public static int sum(int first , int second , int... a){
        int sum =first +second ;
        for(int i: a){
            sum += i;
        }
       return sum ;
    }

//    public static int sum(int[] a){
//        int sum =0;
//        for (int i : a) {
//            sum += i;
//        }
//        return sum ;
//    }
    public static int sum(int a , int b){
        return a+b;
    }
}
