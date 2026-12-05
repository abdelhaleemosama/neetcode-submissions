class Solution {
    private List<List<Integer>> graph;
    private boolean[] visited;
    public boolean validTree(int n, int[][] edges) {
        graph = new ArrayList<>();
        visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        if (hasCycle(0, -1)) {
            return false;
        }

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                return false;
            }
        }

        return true;
    }

    private boolean hasCycle(int node, int parent) {
        visited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (neighbor == parent) {
                continue;
            }
            if (visited[neighbor]) {
                return true;
            }
            if (hasCycle(neighbor, node)) {
                return true;
            }
        }
        return false;
    }
}
