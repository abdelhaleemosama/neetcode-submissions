class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int INF = 2147483647;
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0)
                    q.add(new int[] {r, c});
            }
        }

        while (!q.isEmpty()) {
            int[] cell = q.poll();

            for (int[] dir : directions) {
                int newR = cell[0] + dir[0];
                int newC = cell[1] + dir[1];

                if (newR < 0 || newC < 0 || newR >= rows || newC >= cols
                    || grid[newR][newC] != INF) {
                    continue;
                }

                grid[newR][newC] = 1 + grid[cell[0]][cell[1]];

                q.add(new int[] {newR, newC});
            }
        }
    }
}
