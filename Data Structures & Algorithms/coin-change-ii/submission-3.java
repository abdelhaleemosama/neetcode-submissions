class Solution {
    private int[][] dp;
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        dp = new int[amount + 1][coins.length];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return dfs(amount, coins, 0);
    }

    private int dfs(int target, int[] coins, int index) {
        if (target == 0) {
            return 1;
        }

        if (coins.length == index) {
            return 0;
        }

        if (dp[target][index] != -1) {
            return dp[target][index];
        }

        int res = 0;
        if (target >= coins[index]) {
            res += dfs(target - coins[index], coins, index);
        }
        res += dfs(target, coins, index + 1);

        dp[target][index] = res;
        return res;
    }
}
