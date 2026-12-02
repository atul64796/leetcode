class Solution {
    public double myPow(double x, int n) {

        long N = n;
        boolean isNegative = false;

        if(N < 0)
        {
           isNegative = true;
            N = -N;
        }

        double ans = 1.0;

        while(N > 0)
        {
            if((N % 2) == 1)
            {
                ans *=x;
            }
            x = x * x;
            N /= 2;
        }
     return isNegative ? (1.0 / ans) : ans;
    }
}