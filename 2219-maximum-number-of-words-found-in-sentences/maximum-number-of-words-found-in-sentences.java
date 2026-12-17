class Solution {
    public int mostWordsFound(String[] sentences) {

     int maxWord = 0;
     for(String sentence : sentences)
     {
        String word[] = sentence.split(" ");
            maxWord = Math.max(maxWord,word.length);
     }
     return maxWord;
    }
}
