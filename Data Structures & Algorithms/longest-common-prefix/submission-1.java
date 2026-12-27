class Solution {
    public String longestCommonPrefix(String[] strs) {
        // this logic is pretty good
        // take any element from the string as referecne

        for (int i = 0; i < strs[0].length(); i++) {
            // iteate through other string in the string array
            for (String s : strs) {
                System.out.println(i);
                if(i==strs[0].length() || s.charAt(i)!=strs[0].charAt(i)){
                    return s.substring(0,i);
                }
            }
        }
        return strs[0];
    }
}
