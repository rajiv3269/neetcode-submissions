class Solution {

    public String encode(List<String> strs) {
        
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }
    // 5#Hello5#World //Appended length and # before each String word
    public List<String> decode(String str) {
        int i = 0;
        List<String>res = new ArrayList<>();
        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='#'){
                j++; // finding '#' in the string
            }
            int length = Integer.parseInt(str.substring(i,j));
            i = j+1;
            j=i+length;
            res.add(str.substring(i,j));
            i=j;
        }
        return res;
    }
}
