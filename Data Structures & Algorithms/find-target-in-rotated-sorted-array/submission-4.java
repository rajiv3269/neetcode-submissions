class Solution {
    // one pass solution
    // no need to find min element
    // find out ramp and spike to left and right
    // one half will definatly be sorted need to find that half
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (target == nums[mid])
                return mid;

            // means this half is sorted
            if (nums[l] <= nums[mid]) {
                // search wether target will fall in the sorted window or not
                if (target >= nums[l] && target < nums[mid]) {
                    r = mid - 1; // ramp
                } else {
                    l = mid + 1;
                }
            }

            // unsorted part
            else {
                // window check
                if (target > nums[mid] && target <= nums[r]) { 
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }
        return -1;
    }
}
