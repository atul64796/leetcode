class Solution {
    public int numOfPairs(String[] nums, String target) {

        HashMap<String,Integer> map = new HashMap<>();
        int count = 0;

        for(String s : nums)
        {
            int len = s.length();

            if(target.startsWith(s))
            {
                String remaining = target.substring(len);

                count += map.getOrDefault(remaining,0);
            }

            if(target.endsWith(s))
            {
                String remaining = target.substring(0,target.length() - len);

                count += map.getOrDefault(remaining,0);
            }


            map.put(s,map.getOrDefault(s,0)+1);
        }
        return count;
    }
}
