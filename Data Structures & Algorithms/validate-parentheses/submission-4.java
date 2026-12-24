class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> map = new HashMap();
        map.put('(', ')');
        map.put('[', ']');
        map.put('{', '}');
        int r = 0;
        boolean valid = true;
        Stack<Character> stack = new Stack();
        if (!map.containsKey(s.charAt(0))) return false;
        while (r < s.length()) {
            if (map.containsKey(s.charAt(r)))
                stack.push(map.get(s.charAt(r)));
            else {
                if (!stack.isEmpty() && s.charAt(r) == stack.peek()) {
                    stack.pop();
                }
                else return false;
            }
            r++;
        }
        return stack.isEmpty();
    }
}
