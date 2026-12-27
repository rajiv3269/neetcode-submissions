class Solution {
    public boolean checkInclusion(String s1, String s2) {

        //came up this solution from claude

        if(s1.length()>s2.length()) return false;
        // its good . also equivalent to find all anagrams
        // s1 lenght remains the same but if juggling s1 we can find any substring in S2 or not

        int s1Array[] = new int[26];
        int s2Array[] = new int[26];
        //iterate only length of s1 since that is the target
        for(int i = 0;i<s1.length();i++){
            s1Array[s1.charAt(i)-'a']++;
            s2Array[s2.charAt(i)-'a']++;
        }
        // this found out if starting of s1 present in s2
        if(Arrays.equals(s1Array,s2Array)) return true;

        // check what if its present in the middle of s2
        // since we already checked till s1 length so we will start after s1 length in s2

        for(int i=s1.length();i<s2.length();i++){
            //decrement the unwanted alaphabets 
            int window = i-s1.length();
            s2Array[s2.charAt(i)-'a']++;
            s2Array[s2.charAt(window)-'a']--;
            
            if(Arrays.equals(s1Array,s2Array)) return true;

        }
        return false;

    }
}
