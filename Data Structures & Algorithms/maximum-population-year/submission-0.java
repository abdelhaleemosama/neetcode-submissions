class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] delta = new int[101];
        for (int[] row : logs) {
            delta[row[0] - 1950]++;
            delta[row[1] - 1950]--;
        }
        int alive = 0, peak = 0, first = 1950;
        for (int i = 0; i < delta.length; i++) {
            alive += delta[i];
            if (alive > peak) {
                peak = alive;
                first = 1950 + i;
            }
        }
        return first;
    }
}
