class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        
        int m = matrix.length-1; //row
        int n = matrix[0].length - 1; // col

        int i = 0;
        int j = 0;
        
        ArrayList<Integer> ans = new ArrayList<>();

        while( i <= m && j <= n)
        {
            for(int k = j; k <= n; k++)
            {
                 ans.add(matrix[i][k]);
            }
            i++;

            for(int k = i; k <= m; k++)
            {
                 ans.add(matrix[k][n]);
            }
            n--;

            if(i <= m)
            {
                 for(int k = n; k >= j; k--)
                {
                    ans.add(matrix[m][k]);
                }
                m--;
            }


            if(j <= n)
            {
                 for(int k = m; k >= i; k--)
                {
                    ans.add(matrix[k][j]);
                }
                j++;
            }
           
        }

        return ans;
    }
}