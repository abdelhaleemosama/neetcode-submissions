class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        int INF = Integer.MAX_VALUE;

        Arrays.fill(dist, INF);

        dist[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] tmpDist = Arrays.copyOf(dist, n);
            for (int[] flight : flights) {
                int u = flight[0], v = flight[1], w = flight[2];
                if (dist[u] == INF)
                    continue;

                if (dist[u] + w < tmpDist[v]) {
                    tmpDist[v] = dist[u] + w;
                }
            }

            dist = tmpDist;
        }

        return dist[dst] == INF ? -1 : dist[dst];
    }
}
