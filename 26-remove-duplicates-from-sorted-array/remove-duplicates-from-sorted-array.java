class Solution {
    public int removeDuplicates(int[] nums) {
        
      int n = nums.length;
      int i = 0;
      int j = 0;

      int k = 0;

    while(i < n)
    {
        nums[k] = nums[i];

        while(j < n && nums[i] == nums[j])
        {
            j++;
        }
        
        i = j;
        k++;
    }

    return k;
    }
}