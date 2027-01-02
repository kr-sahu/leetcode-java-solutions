class Solution {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++){
            if (nums[i] == nums[i + 1])
                return true;
            //int k = nums.length - 1;
            //int j = i + 1;
            //while (j <= k){
            //    if (nums[i] == nums[j])
            //        return true;
            //    else j++;
            //    if (nums[i] == nums[k])
            //        return true;
            //    else k--;
            //}
        }
        return false;
    }
}