class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        // intuition is same as top k frequent element
        // bucketsort
        List<String> res = new ArrayList();
       // List<String>[] bucket = new ArrayList[words.length()];
        Map<String, Integer> map = new HashMap();
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        List<String>[] bucket = new ArrayList[Collections.max(map.values()) + 1];
        for (int i = 0; i < bucket.length; i++) {
            bucket[i] = new ArrayList();
        }

        for (String key : map.keySet()) {
            bucket[map.get(key)].add(key);
        }

        for (int i = bucket.length - 1; i > 0; i--) {
            Collections.sort(bucket[i]);
            for (String value : bucket[i]) {
                if (res.size() != k) {
                    res.add(value);
                }
            }
        }
        return res;
    }
}