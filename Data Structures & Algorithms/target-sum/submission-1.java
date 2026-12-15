class Solution {
    private int[][] dp;
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int num : nums) sum += num;

        dp = new int[nums.length][2 * sum + 1];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }

        return backtrack(nums, target, 0, sum);
    }
    private int backtrack(int[] nums, int target, int i, int off) {
        if (i == nums.length) {
            return target == 0 ? 1 : 0;
        }
        if (target + off < 0 || target + off >= dp[0].length) {
            return 0;
        }

        if (dp[i][target + off] != Integer.MIN_VALUE) {
            return dp[i][target + off];
        }

        return dp[i][target + off] = backtrack(nums, target - nums[i], i + 1, off)
            + backtrack(nums, target + nums[i], i + 1, off);
    }
}
