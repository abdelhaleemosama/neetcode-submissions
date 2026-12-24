class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        int INF = Integer.MAX_VALUE;

        Arrays.fill(dist, INF);

        int node = 0;
        int edges = 0;
        int res = 0;

        while (edges < n - 1) {
            visited[node] = true;
            int next = -1;

            for (int i = 0; i < n; i++) {
                if (visited[i])
                    continue;
                int distance = Math.abs(points[node][0] - points[i][0])
                    + Math.abs(points[node][1] - points[i][1]);

                dist[i] = Math.min(distance, dist[i]);

                if (next == -1 || dist[next] > dist[i]) {
                    next = i;
                }
            }

            node = next;
            res += dist[next];
            edges++;
        }

        return res;
    }
}
