import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 1;
        for (int i = 1; i < nums.length; i++){
            if (nums[i] != nums[i-1]){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}

class Duplicates {
    public static void main(String a[]){
        Scanner sc = new Scanner(System.in);
        Solution obj = new Solution();
        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        
        System.out.print("Enter elements to array: ");
        for (int i = 0; i < n; i++)
        nums[i] = sc.nextInt();

        System.out.print("Input: nums = [ ");
        for (int i = 0; i < n; i++){
            System.out.print(nums[i]);
            if (i < n - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");

        int k = obj.removeDuplicates(nums);

        System.out.println();
        System.out.print("Output: ");
        System.out.print(k);
        System.out.print(", nums = [ ");
        for (int i = 0; i < k; i++){
            System.out.print(nums[i]);
            if (i < k - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");
    }
}