class Solution {
    public boolean checkValidString(String s) {
        int minRem = 0, maxRem = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                minRem++;
                maxRem++;
            }
            else if (c == ')') {
                minRem--;
                maxRem--;
            } else {
                minRem--;
                maxRem++;
            }
            if (maxRem < 0)
                return false;
            if (minRem < 0)
                minRem = 0;
        }

        return minRem == 0;
    }
}
