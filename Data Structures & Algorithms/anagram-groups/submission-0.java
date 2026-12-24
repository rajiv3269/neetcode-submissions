class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap();
        for (int i = 0; i < strs.length; i++) {
            //System.out.println(strs[i]);
            char[] c = strs[i].toCharArray();
            Arrays.sort(c);
            String sortedWord = String.valueOf(c);
            //System.out.println(sortedWord);
            if (!map.containsKey(sortedWord)) {
                map.put(sortedWord, new ArrayList());
            } 
            map.get(sortedWord).add(strs[i]);
        }
        return new ArrayList(map.values());
    }
}