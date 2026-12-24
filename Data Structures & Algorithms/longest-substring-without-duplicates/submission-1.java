class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap();
        int l = 0;
        int r = 0;
        int window = 0;
        while (r < s.length()) {
            if (!map.containsKey(s.charAt(r)) || map.get(s.charAt(r)) == 0) {
                map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);
                window = Math.max(window, r - l + 1);
                r++;
            } else {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
            }
        }
        return window;
    }
}
