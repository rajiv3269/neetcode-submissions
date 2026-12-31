class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length<=1) return intervals;
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));
        List<int[]> res = new ArrayList<>();
        int[] currentInterval = intervals[0];
        res.add(currentInterval);

        for (int[] interval : intervals) {
            int current_begin = currentInterval[0];
            int current_end = currentInterval[1];
            int next_begin = interval[0];
            int next_end = interval[1];

            if (current_end >= next_begin) {
                currentInterval[1] = Math.max(current_end, next_end);
            } else {
                res.add(interval);
                currentInterval = interval;
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}
