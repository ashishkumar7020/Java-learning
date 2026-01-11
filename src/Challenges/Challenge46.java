package Challenges;

public class Challenge46 {
    static void main() {
        System.out.println("Welcome To Palindrome Checker : ");
        int[] arr =  PublicArrayUtility.inputArray();
         boolean Palindrome = Palindrome(arr);
         if (Palindrome){
             System.out.println("Your array is Palindrome");
         }else{
             System.out.println("Your array is  not Palindrome");
         }
    }
    public static boolean Palindrome(int[] arr){
         int i=0;
         int j= arr.length-1;
         while(i<j){
             if (arr[i]!=arr[j]){
                 return false;
             }
             i++;
             j--;
         }
           return true;
    }
}

