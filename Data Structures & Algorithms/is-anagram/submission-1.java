class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length()!=t.length()){
            return false;
        }
        Map<Character,Integer> map = new HashMap();
        
        for(Character c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
         for(Character c : t.toCharArray()){
            if(map.containsKey(c)){
                map.put(c,map.getOrDefault(c,0)-1);
            }
        }
        return map.values().stream().allMatch(val -> val==0);
    }
}
