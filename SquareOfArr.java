import java.util.*;

class Solution {
    public int[] sortedSquares(int[] nums) {
        for (int i = 0; i < nums.length; i++)
        nums[i] = nums[i] * nums[i];
    
        for(int i = 0; i < nums.length; i++)
            for(int j = 0; j < i; j++){
                if(nums[i] < nums[j]){
                  int temp = nums[i];
                  nums[i] = nums[j];
                  nums[j] = temp;
                }
            }

        return nums;
    }
}
class SquareOfArr {
    public static void main(String a[]){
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
        System.out.print(" ]\n");

        nums = obj.sortedSquares(nums);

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