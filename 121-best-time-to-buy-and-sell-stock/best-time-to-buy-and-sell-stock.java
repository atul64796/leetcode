class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxProfit = 0;
        int minPrice = prices[0];


        for(int i = 0; i < n; i++)
        {
            if(minPrice > prices[i])
            {
                minPrice = prices[i];
            }

            int Profit = prices[i] - minPrice;

            if(Profit > maxProfit)
            {
                maxProfit = Profit;
            }

        }
        return maxProfit;
    }
}