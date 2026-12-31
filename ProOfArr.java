import java.util.*;
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        int pro = 1, flag = 0, index = 0;
        for (int i = 0; i < nums.length; i++){
            if (nums[i] == 0 && flag == 0){
                flag = 1;
                index =  i;
                continue;
            }
            pro *= nums[i];
        }
        if (flag == 1)
            answer[index] = pro;
        else {
            for (int i = 0; i < nums.length; i++){
                if (nums[i] == 0)
                    answer[i] = pro;
                else 
                    answer[i] = pro/nums[i];
            }
        }
        return answer;
    }
}

/*class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++){
            answer[i] = 1;
            for (int j = 0; j < nums.length; j++){
                if (i == j)
                    continue;
                answer[i] *= nums[j];
            }
        }
        return answer;
    }
}*/