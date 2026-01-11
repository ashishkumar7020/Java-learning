package Challenges;

public class Challenge47 {
    static void main() {
        System.out.println("Welcome to Merging Array:");
        int[] num1= PublicArrayUtility.inputArray();
        int[] num2= PublicArrayUtility.inputArray();
        int[] Merged = Merged(num1, num2);
        System.out.println("Your Merged Sorted Array is :");
        PublicArrayUtility.Display(Merged);
    }
    public static int[] Merged(int[] num1 , int[] num2){
        int i=0;
        int j=0;
        int k=0;
                int newSize = num1.length + num2.length ;
               int[] MergedArray = new int[newSize];
                while( i < num1.length ||  j < num2.length){
                    if (j== num2.length ||  (i < num1.length && num1[i] <  num2[j])){
                        MergedArray[k]=num1[i];
                        k++;
                        i++;
                    }else{
                        MergedArray[k]= num2[j];
                        j++;
                        k++;
                    }
                }
                return MergedArray;
    }

}
