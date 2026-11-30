class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, res, new ArrayList<>(), used);
        return res;
    }

    private void backtrack(
        int[] nums, List<List<Integer>> res, List<Integer> curr, boolean[] used) {
        if (nums.length == curr.size()) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i])
                continue;

            curr.add(nums[i]);
            used[i] = true;

            backtrack(nums, res, curr, used);

            curr.remove(curr.size() - 1);
            used[i] = false;
        }
    }
}
