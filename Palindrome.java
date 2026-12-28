import java.util.*;

class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0)
            return false;
        
        int i, rev = 0;
        for (i = x; i != 0; i/=10)
            rev = (rev * 10) + (i % 10);
        if (rev == x)
            return true;
        else
            return false;
    }
}
public class Palindrome {
    public static void main (String a[]){
        Scanner sc = new Scanner(System.in);
        Solution obj = new Solution();
        System.out.print("Input: x = ");
        int x = sc.nextInt();
        
        if (obj.isPalindrome(x))
            System.out.println("true");
        else
            System.out.println("false");
    }
}
