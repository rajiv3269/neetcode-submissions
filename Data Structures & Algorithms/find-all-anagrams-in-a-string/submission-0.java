class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList();
        int pArray[] = new int[26];
        int sArray[] = new int[26];
        if (p.length() > s.length())
            return new ArrayList();
        for (int i = 0; i < p.length(); i++) {
            pArray[p.charAt(i) - 'a']++;
            sArray[s.charAt(i) - 'a']++;
        }
        if (Arrays.equals(sArray,pArray)) res.add(0);
        for (int i = p.length(); i < s.length(); i++) {
            int window = i - p.length(); // its not window basically the fixed length p for index
            sArray[s.charAt(i) - 'a']++;
            sArray[s.charAt(window) - 'a']--;

            if (Arrays.equals(sArray, pArray)) {
                res.add(window + 1);
            }
        }
        return res;
    }
}
