class Solution {
    public int firstMissingPositive(int[] nums) {
        boolean onePresent = false;
        int res = 0;
        // check for 1 since this is the smallest positive Integer.
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                onePresent = true;
                break;
            }
        }
        if (!onePresent)
            return 1; // means 1 is absent in the array

        // find out out of range numbers which do not fall between 1.....nums.length and mark
        // those as 1 to act as marker means out of range and also all negetives.
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > nums.length || nums[i] <= 0) {
                nums[i] = 1;
            }
        }
        // now is the beatutiful part
        // 3. Use index (val - 1) as a hash key and flip its sign negative
        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);
            int idx = val - 1;
            nums[idx] = -Math.abs(nums[idx]);
        }

        // 4. First positive index indicates (i + 1) is missing
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        // All numbers 1..n are present
        return nums.length + 1;
    }
}