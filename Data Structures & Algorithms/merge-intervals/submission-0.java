class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length <= 1)
            return intervals;
        Arrays.sort(intervals, (array1, array2) -> Integer.compare(array1[0], array2[0]));
        List<int[]> res = new ArrayList();
        res.add(intervals[0]);
        int [] currentInterval = intervals[0];
        for (int[] interval : intervals) {
            int current_begin = currentInterval[0];
            int current_end = currentInterval[1];
            int next_begin = interval[0];
            int next_end = interval[1];

            if(current_end>=next_begin){
                currentInterval[1] = Math.max(current_end,next_end);
            }
            else{
                res.add(interval);
                currentInterval = interval;
            }

        }
        return res.toArray(new int [res.size()][]);
    }
}
