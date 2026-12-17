class Solution {
    private int [] dp;
    public int jump(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return dfs(nums, 0);
    }

    private int dfs(int[] nums, int i) {
        if (i == nums.length - 1) {
            return 0;
        }
        if(dp[i]!= -1){
            return dp[i];
        }
        if (nums[i] == 0) {
            return Integer.MAX_VALUE;
        }

        int res = Integer.MAX_VALUE;

        int end = Math.min(nums.length - 1, i + nums[i]);

        for (int j = i + 1; j <= end; j++) {
            int jumps = dfs(nums, j);

            if (jumps != Integer.MAX_VALUE) {
                res = Math.min(res, 1 + jumps);
            }
        }

        dp[i] = res;
        return res;
    }
}
