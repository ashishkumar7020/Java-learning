package Challenges;

public class Challenge45 {
    static void main() {
        System.out.println("Welcome To Reverse of An Array :");
        int[] arr = PublicArrayUtility.inputArray();
        int[] newArr = Reverse(arr);
        System.out.println("Here is Reverse Array :");
        PublicArrayUtility.Display(newArr);
    }
    public static int[] Reverse(int[] arr){
        int i=0;
        int j= arr.length-1;
        while(i< j) {
            int temp =arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return arr;
    }

}
