import java.util.*;

class Solution {
    public int reverse(int x) {
        int rev = 0;
        for(; x != 0; x/=10){
            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && (x % 10) > 7))
                return 0;

            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && (x % 10) < -8))
                return 0;
            
            rev = (rev * 10) + (x % 10);
        }
        return rev;
    }
}
class Reverse {
    public static void main (String a[]){
        Scanner sc = new Scanner(System.in);
        Solution obj = new Solution();
        int x, result;
        System.out.print("Input: x = ");
        x = sc.nextInt();

        result = obj.reverse(x);
        System.out.print("Output: " + result);
    }
}