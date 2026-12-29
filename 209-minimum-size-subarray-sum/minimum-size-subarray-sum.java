class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       
       int left = 0;
       int minLen = Integer.MAX_VALUE;
       int sum = 0;


        for(int right = 0; right < nums.length; right++)
        {
            sum += nums[right]; 

            while(sum >=  target) // 8 >= 4
            {
                minLen = Math.min(minLen,right - left + 1); //  1 - 0  + 1 = 2; 2 - 1 + 1 = 2
                sum -= nums[left]; // 5 - 1 = 4 ;  8 - 4 = 4;
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}