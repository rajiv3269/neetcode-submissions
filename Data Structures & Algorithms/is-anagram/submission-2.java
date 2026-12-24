class Solution {
    public boolean isAnagram(String s, String t) {

        int[] count = new int[26];
        for(Character c: s.toCharArray()){
            int index = c-'a';
            count[index]++;
        }
        for(Character c: t.toCharArray()){
            int index = c-'a';
            count[index]--;
        }
        return Arrays.stream(count).allMatch(v -> v==0);
    }
}
