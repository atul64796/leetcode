class Solution {
    public int sumFourDivisors(int[] nums) {
        
        int N = 100000 + 1;
      

        int countdivsors[] = new int[N];
        int sumdivsors[] = new int[N];
       
        for(int i = 1; i < N; i++)
        {
            for(int j = i; j < N; j+=i)
            {
                countdivsors[j]++;
                sumdivsors[j]+=i;
            }
        }

        int count = 0;
        int n = nums.length;

        for(int i = 0; i < n; i++)
        {
                if(countdivsors[nums[i]] == 4)
                {
                    count += sumdivsors[nums[i]];
                }
        }

        return count;

    }
}