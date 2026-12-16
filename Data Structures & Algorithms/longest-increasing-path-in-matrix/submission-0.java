class Solution {

    private int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private int[][] dp;

    public int longestIncreasingPath(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int longest = 0;

        dp = new int[rows][cols];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                longest = Math.max(longest, dfs(matrix, i, j, Integer.MIN_VALUE));

            }
        }

        return longest;
    }

    private int dfs(int[][] matrix, int r, int c, int prev) {
        if (matrix[r][c] <= prev) {
            return 0;
        }
        if (dp[r][c] != -1) {
            return dp[r][c];
        }

        int res = 1;
        int rows = matrix.length, cols = matrix[0].length;

        for (int[] dir : directions) {
            if (r + dir[0] >= rows || r + dir[0] < 0 || c + dir[1] < 0 || c + dir[1] >= cols) {
                continue;
            }

            res = Math.max(res, 1 + dfs(matrix, r + dir[0], c + dir[1], matrix[r][c]));
        }

        dp[r][c] = res;

        return res;
    }
}
