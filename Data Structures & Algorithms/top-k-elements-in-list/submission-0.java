class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue(
            (a, b) -> Integer.compare((int) map.get(b), (int) map.get(a))); // maxHeap

        for(Integer key : map.keySet()){
            pq.add(key);
        }
        int[] res = new int[k];
        int index = 0;
        while (k > 0 && !pq.isEmpty()) {
            int value = pq.poll();
            res[index] = value;
            index++;
            k--;
        }
        return res;
    }
}
