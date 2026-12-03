class Solution {
    public int numIslands(char[][] grid) {
        int numOfIslands = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '0')
                    continue;
                numOfIslands += dfs(grid, i, j);
            }
        }
        return numOfIslands;
    }

    private int dfs(char[][] grid, int r, int c) {
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        for (int[] dir : dirs) {
            int newR = r + dir[0];
            int newC = c + dir[1];

            if (newR < 0 || newC < 0 || newR >= grid.length || newC >= grid[0].length) {
                continue;
            }
            if (grid[newR][newC] == '1') {
                grid[newR][newC] = '0';
                dfs(grid, newR, newC);
            }
        }
        return 1;
    }
}
