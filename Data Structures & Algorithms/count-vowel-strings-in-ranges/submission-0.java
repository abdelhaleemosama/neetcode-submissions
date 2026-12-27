class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int n = words.length, m = queries.length;
        int[] prefix = new int[n];
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');

        prefix[0] = vowels.contains(words[0].charAt(0))
                && vowels.contains(words[0].charAt(words[0].length() - 1))
            ? 1
            : 0;

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1];
            if (vowels.contains(words[i].charAt(0))
                && vowels.contains(words[i].charAt(words[i].length() - 1))) {
                prefix[i]++;
            }
        }

        int[] res = new int[m];
        for (int i = 0; i < m; i++) {
            int l = queries[i][0];
            int r = queries[i][1];
            res[i] = prefix[r] - (l > 0 ? prefix[l - 1] : 0);
        }

        return res;
    }
}