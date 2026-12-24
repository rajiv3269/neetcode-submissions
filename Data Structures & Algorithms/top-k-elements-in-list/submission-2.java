class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap();
        List<Integer> [] freq = new ArrayList[nums.length+1]; // List of Arrays
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for(int i = 0;i<freq.length;i++){
            freq[i] = new ArrayList();
        }
        for(Map.Entry entry:map.entrySet()){
            freq[(int)entry.getValue()].add((int)entry.getKey());

        }
        int index = 0;
        int [] res = new int[k];
        for(int i = freq.length-1;i>0;i--){
            for(int n : freq[i]) {
                res[index++] = n;
                if(index==k) return res;
            }

        }
        return res;

    }
}
