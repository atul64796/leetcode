class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int n = s.length();

        if(n == 1)
        {
            return 1;
        }

        int arr[] = new int[128];

        for(int i = 0; i < arr.length;i++)
        {
            arr[i] = -1;
        }

        int left = 0;
        int maxLength = 0;

         // a  b  c   d   e f g h i j k l m n o p r s t u v w x y z
       //   0  1  2     

        for(int right = 0; right < n; right++)
        {
            char ch = s.charAt(right);

            if(arr[ch] >= left)  //  0 >= 0;  1>= 1
            {
                left = arr[ch] + 1; // 0 + 1 = 1; 1 + 1 = 2
            }

            arr[ch] = right; // 0
            maxLength = Math.max(maxLength,right - left + 1);
            // 3
        }
        return maxLength;
    }
}
