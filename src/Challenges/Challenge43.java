package Challenges;

public class Challenge43 {
    static void main() {
        System.out.println("Welcome To Checker of Array : Sorted Or Not");
        int[] nums = PublicArrayUtility.inputArray();
        boolean Increase = Increase(nums);
        boolean Decrease = Decrease(nums);
        if ( Increase || Decrease){
            System.out.println("Array is Sorted");
        }else{
            System.out.println("Array is Not Sorted ");
        }
    }
    public static boolean Increase(int[] nums){
        int i=1;
        while(i< nums.length){
            if (nums[i] < nums[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }
    public static boolean Decrease(int[] nums){
      int i=1;
      while(i < nums.length){
          if (nums[i] > nums[i-1]){
              return false;
          }
          i++;
      }
      return true;
    }

}
