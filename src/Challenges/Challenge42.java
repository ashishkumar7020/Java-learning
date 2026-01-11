package Challenges;

public class Challenge42 {
    static void main() {
        System.out.println("Welcome to Max and Min Array Traversal:");
        int[] arr = PublicArrayUtility.inputArray();
        int Max= Max(arr);
        System.out.println("Maximum element of array is"+Max);
        int Min = Min(arr);
        System.out.println("Minimum element of array is "+Min);

    }
    public static int Max(int[] arr) {
        if (arr.length == 0){
            return Integer.MIN_VALUE;
        }
        int max = arr[0];
        int i = 0;
        while (i < arr.length) {
            if (arr[i] > max) {
                max = arr[i];
            }
            i++;
        }
        return max;
    }
    public static int Min(int[] arr){
        int min=Integer.MIN_VALUE;
        int j=0;
        while(j< arr.length){
             if(arr[j] <min){
                 min=arr[j];
             }
             j++;
        }
        return min;
    }
}
