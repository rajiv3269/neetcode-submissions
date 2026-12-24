class Solution {
    public int findMin(int[] nums) {
        // simple analogy
        // sorted rotated will have 2 half one larger half and other smaller
        // mid is in the smaller sorted half (like 1 in [4, 5, 6, 7, 0, 1, 2]), the minimum is mid
        // itself or to the LEFT of mid

        int l = 0;
        int r = nums.length - 1;
        int ans = Integer.MAX_VALUE;
        if (nums[0] < nums[nums.length - 1])
            return nums[0];
        while (l <= r) {
            int mid = (l + r) / 2;
            if (nums[mid] > nums[nums.length - 1]) { // means mid is in larger half
                l = mid + 1; // move to right where we will get the small
            } else {
                ans = Math.min(ans, nums[mid]); // keep storing the in so far in the lowest sorted half
                r = mid - 1;
            }
        }
        return ans;

    }
}
