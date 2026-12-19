class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)-> Integer.compare(a[0],b[0]));

        List<int[]> res = new ArrayList<>();
        
        res.add(intervals[0]);

        int n = intervals.length;

        for (int i = 1; i < n; i++) {
            int [] prev = res.get(res.size()-1);
            if(intervals[i][0] <= prev[1]){
                prev[1] = Math.max(intervals[i][1],prev[1]);
                continue;
            }

            res.add(intervals[i]);

        }

        return res.toArray(new int [res.size()][]);
    }
}
