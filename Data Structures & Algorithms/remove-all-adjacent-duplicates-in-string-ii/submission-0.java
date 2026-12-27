class Solution {
    public String removeDuplicates(String s, int k) {
        // pretty intuitive
        Stack <int[]> stack = new Stack();

        for (int i = 0; i < s.length(); i++) {
            if (!stack.isEmpty() && stack.peek()[0] == s.charAt(i)) {
                stack.peek()[1]++;
            } else {
                stack.push(new int[] {s.charAt(i), 1});
            }
            if (stack.peek()[1] == k) {
                stack.pop();
            }
        }
        StringBuilder sb =new StringBuilder();
        while (!stack.isEmpty()) {
            int[] top = stack.pop();
            sb.append(String.valueOf((char) top[0]).repeat(top[1]));
        }
        return sb.reverse().toString();
    }
}