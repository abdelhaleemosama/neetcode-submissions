class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        DSU dsu = new DSU(n);

        List<int[]> edges = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int distance =
                    Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
                edges.add(new int[] {distance, i, j});
            }
        }

        edges.sort((a, b) -> Integer.compare(a[0], b[0]));
        int res = 0;
        int count = 0;
        for (int[] edge : edges) {
            if (count == n - 1)
                break;
            if (dsu.union(edge[1], edge[2])) {
                res += edge[0];
                count++;
            }
        }

        return res;
    }
}
class DSU {
    int[] parent, size;

    public DSU(int n) {
        size = new int[n + 1];
        parent = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            size[i] = 1;
            parent[i] = i;
        }
    }

    public int find(int n) {
        if (parent[n] != n) {
            parent[n] = find(parent[n]);
        }
        return parent[n];
    }

    public boolean union(int u, int v) {
        int pu = find(u), pv = find(v);

        if (pu == pv)
            return false;

        if (pu > pv) {
            int tmp = pu;
            pu = pv;
            pv = tmp;
        }

        parent[pu] = pv;

        size[pv] += size[pu];

        return true;
    }
}