class Solution {
    public String minWindow(String s, String t) {
        // this is quite intuitive
        //  track what you got and what you need and also do take care of the count/freq of char
        Map<Character, Integer> tMap = new HashMap();
        Map<Character, Integer> sMap = new HashMap();
        int l = 0;
        int r = 0;
        int have = 0;
        int need = 0;
        int res = Integer.MAX_VALUE;
        int[] window = new int[] {-1, -1};
        for (int i = 0; i < t.length(); i++) {
            tMap.put(t.charAt(i), tMap.getOrDefault(t.charAt(i), 0) + 1);
        }
        need = tMap.size();
        while (r < s.length()) {
            sMap.put(s.charAt(r), sMap.getOrDefault(s.charAt(r), 0) + 1);
            if (tMap.containsKey(s.charAt(r)) && tMap.get(s.charAt(r)).equals(sMap.get(s.charAt(r))))
                have++;

            while (have == need) {
                if (r - l + 1 < res) {
                    res = r - l + 1;
                    window[0] = l;
                    window[1] = r;
                }
                // shrink the window from l pointer from left.
                sMap.put(s.charAt(l), sMap.getOrDefault(s.charAt(l), 0) - 1);
                if (tMap.containsKey(s.charAt(l)) && sMap.get(s.charAt(l)) < tMap.get(s.charAt(l))) {
                    have--;
                }
                l++;
            }
            r++;
        }
        return res == Integer.MAX_VALUE ? "" : s.substring(window[0], window[1] + 1);
    }
}
