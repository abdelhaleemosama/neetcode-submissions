class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int l = -1, r = -1;
        int max = nums[0], min = nums[n - 1];

        for (int i = 0; i < n; i++) {
            max = Math.max(max, nums[i]);
            if (nums[i] < max) {
                r = i;
            }
            min = Math.min(min, nums[n - i - 1]);
            if (nums[n - i - 1] > min) {
                l = n - i - 1;
            }
        }

        return l == -1 ? 0 : r - l + 1;
    }
}
