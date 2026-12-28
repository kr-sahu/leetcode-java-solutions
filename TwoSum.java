import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        int i, j;

        for(i = 0; i < nums.length; i++){
            for(j = i + 1; j < nums.length; j++){
                if (nums[i] + nums[j] == target){
                    arr[0] = i;
                    arr[1] = j;
                    break;
                }
            }
        }
        return arr;
    }
}
class TwoSum {
    public static void main (String a[]){
        Scanner sc = new Scanner(System.in);
        Solution obj = new Solution();
        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        
        System.out.print("Enter elements to array: ");
        for (int i = 0; i < n; i++)
        nums[i] = sc.nextInt();

        System.out.print("Target: ");
        int target = sc.nextInt();

        System.out.print("Input: nums = [ ");
        for (int i = 0; i < n; i++){
            System.out.print(nums[i]);
            if (i < n - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");
        System.out.println();
        System.out.println("Target: " + target);

        int[] arr = obj.twoSum(nums, target);
        System.out.println("Output: [ " + arr[0] + ", " + arr[1] + " ]");

    }
}