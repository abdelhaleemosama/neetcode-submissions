class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;

        boolean[][] visited = new boolean[n][n];

        int[][] dirs = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        pq.offer(new int[] {0, 0, grid[0][0]});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int elev = curr[2], r = curr[0], c = curr[1];

            if (r == n - 1 && c == n - 1) {
                return elev;
            }

            for (int[] dir : dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr < 0 || nc < 0 || nr >= n || nc >= n || visited[nr][nc]) {
                    continue;
                }
                visited[nr][nc] = true;
                pq.offer(new int[] {nr, nc, Math.max(grid[nr][nc], elev)});
            }
        }

        return n * n;
    }
}
