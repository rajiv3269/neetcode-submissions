class Solution {
    public String longestPalindrome(String s) {
        int resLength = 0; // end of subString
        int resIdx = 0; // start of substring

        for (int i = 0; i < s.length(); i++) {
            // odd index
            int l = i;
            int r = i;
            // expland outward to both left and right
            // and we have to repeat for both odd and even index
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > resLength) {
                    resIdx = l;
                    resLength = r - l + 1;
                }
                l--;
                r++;
            }
            // the odd and even will run for every i
            // even index
            l = i;
            r = i + 1;
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > resLength) {
                    resIdx = l;
                    resLength = r - l + 1;
                }
                l--;
                r++;
            }
        }
        return s.substring(resIdx, resIdx + resLength);
    }
}
