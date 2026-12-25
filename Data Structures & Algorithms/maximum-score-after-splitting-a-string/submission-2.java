class Solution {
    public int maxScore(String s) {
        int zeros = 0, ones = 0, res = 0;

        for (char c : s.toCharArray()) {
            if (c == '1') {
                ones++;
            }
        }

        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == '1') {
                ones--;
            } else {
                zeros++;
            }

            res = Math.max(res, zeros + ones);
        }

        return res;
    }
}