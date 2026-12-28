import java.util.*;
class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++)
        nums[i] = nums[i] + nums[i-1];
        return nums;
    }
}
class newn {
    public static void main (String a[]){
        Scanner sc = new Scanner(System.in);
        Solution ss = new Solution();
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int[] nums = new int[size];

        System.out.print("Enter elements to array: ");
        for (int i = 0; i < size; i++)
        nums[i] = sc.nextInt();

        System.out.print("Input: [ ");
        for (int i = 0; i < size; i++){
            System.out.print(nums[i]);
            if (i < nums.length - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");
        
        nums = ss.runningSum(nums);

        System.out.println();
        System.out.print("Output: [ ");
        for (int i = 0; i < size; i++){
            System.out.print(nums[i]);
            if (i < nums.length - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");
        sc.close();
    }
}