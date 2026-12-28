import java.util.*;
class Solution {
    public int fib(int n) {
        int x = 0, y = 1, sum = 0;
        for (int i = 0; i < n; i++){
            x = y;
            y = sum;
            sum = x + y;
        }
        return sum;
    }
}
class Fibonacci {
    public static void main(String a[]){
        Scanner sc = new Scanner(System.in);
        Solution obj = new Solution();
        int n;
        System.out.print("Input: n = ");
        n = sc.nextInt();
        int result = obj.fib(n);
        System.out.println("Output: " + result);
    }
}