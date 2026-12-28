import java.util.*;

class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
class PlusOne {
    public static void main (String a[]){
        Scanner sc = new Scanner(System.in);
        Solution obj = new Solution();
        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] digits = new int[n];
        
        System.out.print("Enter elements to array: ");
        for (int i = 0; i < n; i++)
        digits[i] = sc.nextInt();

        System.out.print("Input: digits = [ ");
        for (int i = 0; i < n; i++){
            System.out.print(digits[i]);
            if (i < n - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");

        int[] arr = obj.plusOne(digits);

        System.out.println();
        System.out.print("Output: [ ");
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
            if (i < arr.length - 1)
                System.out.print(", ");
        }
        System.out.print(" ]");
        sc.close();
    }
}