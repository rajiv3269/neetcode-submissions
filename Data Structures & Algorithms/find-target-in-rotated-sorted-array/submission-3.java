class Solution {
    public int search(int[] nums, int target) {
        // there is 2 pass solution
        // 1) you find the min and then from that min element index you do a binary search
        // 2) one pass solution
        // both is O(log(n)) solution
        int minElementIndex = findMin(nums);
        return binarySearch(nums, target, minElementIndex);
    }

    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int ans = Integer.MAX_VALUE;
        int minElementIndex = 0;
        if (nums[0] < nums[nums.length - 1]) // means already sorted
            return 0;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (nums[mid] > nums[nums.length - 1]) {
                l = mid + 1;
            } else {
                ans = Math.min(ans, nums[mid]);
                minElementIndex = mid;
                r = mid - 1;
            }
        }
        return minElementIndex;
    }

    public int binarySearch(int[] nums, int target, int pivot) {
        int l = 0;
        int r = 0;
        if (nums[pivot] == target)
            return pivot;
        if (nums[0] < nums[nums.length - 1]) {
            r = nums.length - 1;
        }
        // intuitive that greater element will be left of pivot but not always think [5,1,3] 
        // ideally in rotated sorted there could be greater to both left and right of pivot so need to find which half target could be
        // here also we have put in the larger /smaller half
        else if (target > nums[nums.length - 1]) {
            l = 0;
            r = pivot - 1;
        } else {
            l = pivot + 1;
            r = nums.length - 1;
        }
        System.out.println(pivot);
        while (l <= r) {
            int mid = (l + r) / 2;
            if (target > nums[mid]) {
                l = mid + 1;
            } else if (target == nums[mid]) {
                return mid;
            } else {
                r = mid - 1;
            }
        }
        return -1;
    }
}
