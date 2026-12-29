class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int res = 0, sum = 0;
        Map<Integer, Integer> prefix = new HashMap<>();
        prefix.put(0, 1);

        for (int num : nums) {
            sum += num;
            int remainder = sum % k;
            remainder = (remainder + k) % k;

            res += prefix.getOrDefault(remainder, 0);

            prefix.put(remainder, prefix.getOrDefault(remainder, 0) + 1);
        }

        return res;
    }
}