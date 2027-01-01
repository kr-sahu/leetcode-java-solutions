class Solution {
    public boolean isPowerOfTwo(int n) {
        while (true){
            if (n == 0) 
                return false;
            if (n == 1)
                return true;
            else if (n % 2 == 0)
                n /= 2;
            else 
                return false;
        }
    }
}