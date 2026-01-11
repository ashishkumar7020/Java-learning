package U5_WhileLoop_Methods_Arrays;

public class Array {
    static void main() {
   // this is for declaration of array;
        int[] arr = new int[10];
        // this is for initialization of array ;
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        arr[4] = 5;
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);


        int[] myArr= {1,2,3,4,5};

        System.out.println(myArr[0]);
        System.out.println(myArr[1]);
       System.out.println(myArr[2]);
        System.out.println(myArr[3]);
        System.out.println(myArr[4]);


      // Array Traversal ;
  int [] newArr = {1,4,7,9,6,0};
   int indx ;
        for(indx=0;indx < newArr.length;indx++){
            System.out.println(newArr[indx]);
            }

   String[] strArr = new String[4];
      String[] newStrArr ={"first" , "second" , "third", "","", ""};
        System.out.println(newStrArr.length);








    }
}
