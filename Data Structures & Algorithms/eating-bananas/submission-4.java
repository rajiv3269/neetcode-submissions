class Solution {
    // binary search solution
    //  can we say something that if koko can eat the max of bananas from thr pile then it
    //  canpribably able to eat all the banans in mentioned time h need to determine min speed that
    //  koko wants to finish all
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();
        int res = r;
        while (l <= r) {
            long totalTime = 0;
            int mid = (l + r) / 2;
            for (Integer pile : piles) {
                totalTime += ((long)pile+mid-1)/mid; // equivalent to ceil(pile / mid)
            }
            if (totalTime <= h) {
                res = Math.min(res, mid);
                r = mid - 1; // able to finish on oer before threshhold but need to find min time so traverse left

            } else {
                l = mid + 1; // we hae to increase the spped
            }
        }
        return res;
    }
}
