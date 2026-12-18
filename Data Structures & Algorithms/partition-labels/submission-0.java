class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> end = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            end.put(s.charAt(i), i);
        }

        List<Integer> res = new ArrayList<>();

        int currSize = 0, r = 0;

        for (int l = 0; l < s.length(); l++) {
            currSize++;
            r = Math.max(r, end.get(s.charAt(l)));
            if (r == l) {
                res.add(currSize);
                currSize = 0;
                l = r;
            }
        }
        return res;
    }
}
