class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // the brute force is pretty inituitive O(n*k)
        // but there is a lot of repeated work we do in brute force
        // we use Monotoniq Q for this whwre we can remove/add in the front and also remove from
        // back so lowest values will be always in the right and the highest one keep shifting left
        // Arrange the Q in decreasing order
        Deque<Integer> dq = new ArrayDeque();
        int[] res =
            new int[nums.length - k + 1]; // nums.length-k+1 gives us number of windows with k

        for (int i = 0; i < nums.length; i++) {
            // check for any out of bound indicies which is i-k
            while (!dq.isEmpty() && dq.peekFirst() == i - k) {
                dq.pollFirst();
            }
            // remove smaller elements
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }
            dq.offer(i);

            if (i >= k - 1) {
                res[i - k + 1] = nums[dq.peekFirst()];
            }
        }
        return res;
    }
}
