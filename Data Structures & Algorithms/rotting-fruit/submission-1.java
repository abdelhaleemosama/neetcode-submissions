class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int countFresh = 0;
        int rows = grid.length;
        int cols = grid[0].length;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[] {i, j});
                }
                if (grid[i][j] == 1) {
                    countFresh++;
                }
            }
        }

        int minutes = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (countFresh > 0 && !q.isEmpty()) {
            int levelSize = q.size();

            for (int i = 0; i < levelSize; i++) {
                int[] cell = q.poll();
                for (int[] dir : directions) {
                    int newR = dir[0] + cell[0];
                    int newC = dir[1] + cell[1];

                    if (newR < 0 || newC < 0 || newR >= rows || newC >= cols
                        || grid[newR][newC] != 1) {
                        continue;
                    }
                    countFresh--;
                    grid[newR][newC] = 2;
                    q.add(new int[] {newR, newC});
                }
            }
            minutes++;
        }

        return countFresh == 0 ? minutes : -1;
    }
}
