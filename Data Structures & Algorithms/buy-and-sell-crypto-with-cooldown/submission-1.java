class Solution {
    private int[][] dp;
    public int maxProfit(int[] prices) {
        dp = new int [prices.length][2];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return recurse(prices, true, 0);
    }

    private int recurse(int[] prices, boolean canBuy, int i) {
        
        if (i >= prices.length) {
            return 0;
        }

        int state = canBuy? 1:0;

        if(dp[i][state] != -1){
            return dp[i][state];
        }

        int skip = recurse(prices, canBuy, i + 1);

        if (canBuy) {
            int buy = recurse(prices, false, i + 1) - prices[i];
            dp[i][state] =  Math.max(buy, skip);
        } else {
            int sell = recurse(prices, true, i + 2) + prices[i];
            dp[i][state] =  Math.max(sell, skip);
        }

        return dp[i][state];
    }
}
