class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int p1 = cost[1];
        int p2 = cost[0];

        for(int i = 2;i<cost.length;i++){
            int curr = Math.min(p1,p2)+cost[i];
            p2 = p1;
            p1 = curr;
        }
        return Math.min(p1,p2);
    }
}
