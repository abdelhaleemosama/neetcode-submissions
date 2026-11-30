class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, nums, target, 0, new ArrayList<>());
        return result;
    }

    private void backtrack(
        List<List<Integer>> res, int[] candidates, int target, int index, List<Integer> curr) {
        if (target < 0) {
            return;
        }
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int i = index; i < candidates.length; i++) {
            curr.add(candidates[i]);
            backtrack(res, candidates, target - candidates[i], i, curr);
            curr.remove(curr.size()-1);
        }
    }
}
