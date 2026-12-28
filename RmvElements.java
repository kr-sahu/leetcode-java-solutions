import java.util.*;

class Solution {
    public int removeElement(int[] nums, int val) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[count] = nums[i];
                count++;
            }
        }
        return count;
    }
}

class RmvElements {
    public static void main (String a[]){
        Scanner sc = new Scanner(System.in);
        Solution obj = new Solution();
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int[] nums = new int[size];

        System.out.print("Enter elements to array: ");
        for (int i = 0; i < size; i++)
            nums[i] = sc.nextInt();

        System.out.print("Enter value to remove: ");
        int val = sc.nextInt();

        System.out.print("Input: nums = [ ");
        for (int i = 0; i < size; i++){
            System.out.print(nums[i]);
            if (i < nums.length - 1)
                System.out.print(", ");
        }
        System.out.print(" ], val = " + val);

        int length = obj.removeElement(nums, val);

        System.out.println();
        System.out.print("Output: " + length + ", nums = [");
        for (int i = 0; i < length; i++){
            System.out.print(nums[i]);
            if (i < length - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");
        sc.close();
    }
}