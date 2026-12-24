class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> map = new HashMap();
        int l=0;int r=0;int length=0;int maxFreq = 0;
        while(r<s.length()){
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            maxFreq = Math.max(maxFreq,map.get(s.charAt(r)));
            // window length formula is r-l+1
            // r-l+1-maxFreq = number of changes required 
            // what does maxfreq signifies : I mean if a charactwr has more number of occurences then its the max available in the string and we will replace other strings with the max freq charctaer to make overall longest substring of unique elements

            while((r-l+1)-maxFreq > k){ //exceeding replacements allowed shrink the winddow 
                map.put(s.charAt(l),map.getOrDefault(s.charAt(l),0)-1);
                l++;
            }
            length = Math.max(length,r-l+1);
            r++;
        }
        return length;
    }
}
