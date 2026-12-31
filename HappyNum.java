class Solution {
    public boolean isHappy(int n) {
        if (n == 1 || n == 7)
            return true;
        while (true){
            int sum = 0;
            while (n > 0){
                sum += (n % 10)*(n % 10);
                n /= 10;
            }
            n = sum;
            if (n == 1 || n == 7)
                return true;
            if (n < 10 && (n != 1 || n != 7))
                return false;
        }
    }
}