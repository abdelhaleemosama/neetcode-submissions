class Solution {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];

        dp[0] = 1;

        for (int i = coins.length - 1; i >= 0; i--) {
            for (int t = 1; t <= amount; t++) {
                dp[t] += (coins[i] <= t ? dp[t - coins[i]] : 0);
            }
        }

        return dp[amount];
    }
}
