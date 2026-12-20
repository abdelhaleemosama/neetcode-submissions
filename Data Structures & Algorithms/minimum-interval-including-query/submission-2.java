class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = queries.length;
        int m = intervals.length;

        int[][] sortedQ = new int [n][2];

        for (int i = 0; i < n; i++) {
            sortedQ[i] = new int[]{queries[i],i};
        }

        Arrays.sort(sortedQ, (a, b) -> Integer.compare(a[0], b[0]));

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));

        int index = 0;
        int[] res = new int[n];

        for (int[] query : sortedQ) { 

            while (index < m && intervals[index][0] <= query[0]) {
                pq.offer(new int[] {intervals[index][0], intervals[index][1],
                    intervals[index][1] - intervals[index][0] + 1});

                index++;
            }

            while (!pq.isEmpty() && pq.peek()[1] < query[0]) {
                pq.poll();
            }
            
            res[query[1]] = pq.isEmpty() ? -1 : pq.peek()[2];
        }

        return res;
    }
}
