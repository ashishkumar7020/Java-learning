package U5_WhileLoop_Methods_Arrays;

public class Array2D {
    static void main() {
    int[][] newArr = new int[2][2];
    int [][] inArr = {{2,3},{8,7,}};

    newArr[0][0] =5;


    int[][] array = {{1,2},{3,4},{5,6}};
        System.out.println(array[0].length);

     int i=0;
     while(i < array.length){
         int j=0;
         while(j < array[i].length){
             System.out.print(array[i][j]+" ");
             j++;
         }
         System.out.println();
         i++;
     }

    }
}
