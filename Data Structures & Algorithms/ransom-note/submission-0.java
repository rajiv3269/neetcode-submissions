class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        // similar to permutation
        int rArray[] = new int[26];
        int mArray[] = new int[26];

        for (int i = 0; i < ransomNote.length(); i++) {
            rArray[ransomNote.charAt(i) - 'a']++;
        }
        for (int i = 0; i < magazine.length(); i++) {
            mArray[magazine.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (mArray[i] < rArray[i])
                return false;
        }
        return true;
    }
}