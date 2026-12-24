class Solution {
    public boolean isOneEditDistance(String s, String t) {
        // its easy

        if (Math.abs(s.length() - t.length()) > 1)
            return false;
        int i = 0;
        int j = 0;
        int edit = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
                j++;
            } else {
                edit++;
                if (edit > 1)
                    return false;

                if (s.length() > t.length()) {
                    i++; // delete from s
                } else if (t.length() > s.length()) {
                    j++; // add to s
                } else {
                    i++;
                    j++;
                    // replace
                }
            }
        }

        if (i < s.length() || j < t.length()) {
            edit++;
        }

        return edit == 1;
    }
}
