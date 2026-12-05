class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        int n = edges.length;
        for(int i = 0; i<=n;i++){
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[n+1];

        for(int[] edge:edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);

            indegree[edge[0]]++;
            indegree[edge[1]]++;

        }
        Queue <Integer> q = new LinkedList<>();
        
        for(int i = 0;i<=n;i++){
            if(indegree[i] == 1){
                q.offer(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            indegree[node]--;
            for(int neighbor: graph.get(node)){
                indegree[neighbor] -- ;
                if(indegree[neighbor] == 1){
                    q.offer(neighbor);
                }
            }
        }
        
        for(int i = n-1;i>0;i--){
            int u = edges[i][0];
            int v = edges[i][1];
            if(indegree[u] == 2 && indegree[v]>=2){
                return new int[]{u,v};
            }
        }
        return edges[n-1];
    }
}
