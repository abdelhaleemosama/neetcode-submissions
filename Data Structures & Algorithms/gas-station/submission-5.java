class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int start = n-1, end = 0;
        int curr = gas[start] - cost[start];

        while (start > end) {
            if (curr < 0) {
                start--;
                curr += (gas[start] - cost[start]);
            } else {
                curr += (gas[end] - cost[end]);
                end++;
            }
        }
        return curr >= 0 ? start : -1;
    }
}
