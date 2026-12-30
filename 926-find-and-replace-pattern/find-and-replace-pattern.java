class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        
    

        List<String> ans = new ArrayList<>();


        for(String word : words )
        {
            int map1[] = new int [26];
            int map2[] = new int [26];
            
            boolean match = true;
           
            
            for(int i = 0; i < pattern.length(); i++)
            {

                int p =  pattern.charAt(i) - 'a';  // 0
                int w =  word.charAt(i) - 'a'; // 12
            

                if(map1[p] != 0 && map1[p] !=  w + 1) // 0 != 1 &&  0 != 12 + 1 
                {
                    match = false;
                    break;
                }
                if(map2[w] != 0 && map2[w] !=  p + 1) 
                {
                    match = false;
                    break;
                }

                map1[p] = w + 1; //  0 + 1 = 1
                map2[w] = p + 1; // 0 + 1 = 1

               

        }

        if(match)
        {
            ans.add(word);
        }

        }
         return ans;
    }
}