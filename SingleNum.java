class Solution {
    public int singleNumber(int[] nums) {
        for (int i = 0; i < nums.length; i++){
            int count = 0;
            int key = nums[i];

            for (int j = 0; j < nums.length; j++){
                if (key == nums[j])
                    count++;
                if (count == 2)
                    break;
            }
            if(count == 1)
                return nums[i];
        }
        return 0;
    }
}

/*class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;  // XOR accumulates
        }
        return result;
    }
}*/