class Solution {
    private int[][] dp;
    private int m, n;
    public int minDistance(String word1, String word2) {
        m = word1.length();
        n = word2.length();

        dp = new int[m + 1][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return dfs(0, 0, word1, word2);
    }
    private int dfs(int i, int j, String s, String t) {
        if (i == m) {
            return n - j;
        }
        if (j == n) {
            return m - i; //-1?
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (s.charAt(i) == t.charAt(j)) {
            return dfs(i + 1, j + 1, s, t);
        }

        int res = Math.min(dfs(i + 1, j, s, t), dfs(i, j + 1, s, t));
        res = Math.min(res, dfs(i + 1, j + 1, s, t));

        dp[i][j] = 1 + res;
        return 1 + res;
    }
}
