class Solution {

    // goto solution similar to single pass window check
    public int search(int[] nums, int target) {
        // a cleaner solution using min element
        int pivot = findMin(nums);
        // window check 
        int l = 0;
        int r = nums.length - 1;
        if (target >= nums[pivot] && target <= nums[nums.length - 1]) {
            // target present between min and last elemnt
            l = pivot;
        } else {
            r = pivot - 1;
        }

        // normal binary
        while (l <= r) {
            int mid = (l + r) / 2;
            if (target > nums[mid]) {
                l = mid + 1;
            } else if (target == nums[mid])
                return mid;
            else {
                r = mid - 1;
            }
        }

        return -1;
    }

    private int findMin(int[] nums) {
        if (nums[0] <= nums[nums.length - 1] || nums.length == 1)
            return 0;
        int l = 0;
        int r = nums.length - 1;
        int ans = Integer.MAX_VALUE;
        int minIdx = 0;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (nums[mid] > nums[nums.length - 1]) {
                // sorted half
                l = mid + 1;
            } else {
                ans = Math.min(ans, nums[mid]); // this to find the min element;
                minIdx = mid;
                r = mid - 1;
            }
        }
        return minIdx;
    }
}
