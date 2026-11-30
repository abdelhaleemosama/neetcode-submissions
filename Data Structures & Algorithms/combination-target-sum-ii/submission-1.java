class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, candidates, target, 0, new ArrayList<>());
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
            if (index < i && candidates[i] == candidates[i - 1]) {
                continue;
            }

            if (candidates[i] > target) {
                return;
            }

            curr.add(candidates[i]);
            backtrack(res, candidates, target - candidates[i], i + 1, curr);
            curr.remove(curr.size() - 1);
        }
    }
}
