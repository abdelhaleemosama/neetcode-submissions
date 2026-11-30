class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(res, n, 0, 0, new StringBuilder());

        return res;
    }

    private void backtrack(List<String> res, int n, int open, int close, StringBuilder curr) {
        if (curr.length() == 2 * n) {
            res.add(curr.toString());
            return;
        }
        if (open < n) {
            curr.append('(');
            backtrack(res, n, open + 1, close, curr);
            curr.deleteCharAt(curr.length() - 1);
        }
        if (close < open) {
            curr.append(')');
            backtrack(res, n, open, close + 1, curr);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
