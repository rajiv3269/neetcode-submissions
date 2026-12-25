class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int res = 0;
        Arrays.sort(intervals, (a1, a2) -> Integer.compare(a1[1], a2[1]));
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            int current_start = intervals[i][0];
            int current_end = intervals[i][1];

            // check overlap codition
            if (current_start < prevEnd) {
                res++;
            } else {
                prevEnd = current_end;
            }
        }
        return res;
    }
}
