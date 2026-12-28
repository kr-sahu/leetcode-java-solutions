import java.util.*;

class Solution {
    public int moveZeroes(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[count] = nums[i];
                count++;
            }
        }
        for (int i = count; i < nums.length; i++)
            nums[i] = 0;
        
        return 1;
    }
}
class MoveZeroes {
    public static void main (String a[]){
        Scanner sc = new Scanner(System.in);
        Solution obj = new Solution();
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int[] nums = new int[size];

        System.out.print("Enter elements to array: ");
        for (int i = 0; i < size; i++)
            nums[i] = sc.nextInt();

        System.out.print("Input: nums = [ ");
        for (int i = 0; i < size; i++){
            System.out.print(nums[i]);
            if (i < nums.length - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");

        obj.moveZeroes(nums);

        System.out.println();
        System.out.print("Output: [ ");
        for (int i = 0; i < size; i++){
            System.out.print(nums[i]);
            if (i < size - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");
        sc.close();
    }
}