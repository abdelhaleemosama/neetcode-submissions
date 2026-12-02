class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();

        if (digits.length() == 0) {
            return res;
        }

        String[] digitsMap = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

        backtrack(digits, 0, res, new StringBuilder(), digitsMap);

        return res;
    }

    private void backtrack(
        String digits, int index, List<String> res, StringBuilder curr, String[] map) {
        if (index == digits.length()) {
            res.add(curr.toString());
            return;
        }

        String letters = map[digits.charAt(index) - '0'];

        for (char c : letters.toCharArray()) {
            curr.append(c);
            backtrack(digits, index + 1, res, curr, map);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
