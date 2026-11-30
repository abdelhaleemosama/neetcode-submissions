class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        generateSubsets(res,curr,0,nums);
        return res;
    }

    private void generateSubsets(List<List<Integer>> res, List<Integer> curr, int i, int[] nums) {
        if (i >= nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[i]);
        generateSubsets(res, curr, i + 1, nums);
        curr.remove(curr.size() - 1);
        generateSubsets(res, curr, i + 1, nums);
    }
}
