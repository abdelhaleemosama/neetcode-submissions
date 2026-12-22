class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int INF = Integer.MAX_VALUE;
        int[][] dist = new int[n][k + 2];
        for (int[] row : dist) {
            Arrays.fill(row, INF);
        }
        dist[src][0] = 0;

        List<int[]>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        for (int[] flight : flights) {
            adj[flight[0]].add(new int[] {flight[1], flight[2]});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));

        pq.offer(new int[] {src, -1, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0], stops = curr[1], cost = curr[2];

            if (node == dst) {
                return cost;
            }
            if (stops == k || dist[node][stops + 1] < cost)
                continue;
            for (int[] neighbor : adj[node]) {
                int nei = neighbor[0], w = neighbor[1];
                int nextCost = cost + w;
                int nextStops = stops + 1;

                if (dist[nei][nextStops + 1] > nextCost) {
                    dist[nei][nextStops + 1] = nextCost;
                    pq.offer(new int[] {nei, nextStops, nextCost});
                }
            }
        }

        return -1;
    }
}
