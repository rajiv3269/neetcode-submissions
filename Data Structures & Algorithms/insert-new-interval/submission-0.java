class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList();
        for (int[] interval : intervals) {
            if (newInterval == null || interval[1]< newInterval[0]) { // non overlap 
                res.add(interval);
            }
            // insertion
            else if (interval[0] > newInterval[1]) { // who finish first 
                res.add(newInterval);
                res.add(interval);
                newInterval = null;
            }

            else {
                // overlap
                newInterval[0] = Math.min(interval[0], newInterval[0]);
                newInterval[1] = Math.max(interval[1], newInterval[1]);
            }
        }
        if (newInterval != null) res.add(newInterval); // last if it do not feet in between 
        return res.toArray(new int[res.size()][]);
    }
}

//1. check overlap
//2. check which is finishing first means then the interval will
