class Solution {
    public String decodeString(String s) {
        Stack<String> stack = new Stack();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ']') {
                stack.push(String.valueOf(s.charAt(i)));
            } else {
                StringBuilder sb1 = new StringBuilder();

                // means we found a closing square bracket
                // solve inside the bracket how? find opening square from square
                while (!stack.peek().equals("[")) {
                    sb1.insert(0, stack.pop());
                }
                stack.pop();

                // one more sb for the digit
                StringBuilder sb2 = new StringBuilder();
                while (!stack.isEmpty() && Character.isDigit(stack.peek().charAt(0))) {
                    sb2.insert(0, stack.pop());
                }
                int k = Integer.parseInt(sb2.toString());
                String repeated = sb1.toString().repeat(k);
                stack.push(repeated);
            }
        }
        StringBuilder res = new StringBuilder();

        while (!stack.isEmpty()) {
            res.insert(0, stack.pop());
        }
        return res.toString();
    }
}