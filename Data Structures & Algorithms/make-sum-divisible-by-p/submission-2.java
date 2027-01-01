class Solution {
    public int minSubarray(int[] nums, int p) {
        int n = nums.length;
        long sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int rem = (int) sum % p;
        if (rem == 0)
            return 0;

        int min = n;
        long curr = 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        for (int i = 0; i < n; i++) {
            curr = (curr + nums[i]) % p;
            int target = (int) (curr - rem + p) % p;
            if (map.containsKey(target)) {
                min = Math.min(min, i - map.get(target));
            }
            map.put((int) curr, i);
        }

        return min == n ? -1 : min;
    }
}