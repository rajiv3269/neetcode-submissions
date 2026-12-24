class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int op[] = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < temperatures.length; i++) {
            if (stack.isEmpty()) {
                stack.push(i);
                continue;
            }
            while (!stack.isEmpty()) {
                int stackIndex = stack.peek();
                int stackElement = temperatures[stackIndex];
                if (temperatures[i] > stackElement) {
                    stackIndex = stack.pop();
                    op[stackIndex] = i - stackIndex;
                }
                else{
                    break;
                }
            }
            stack.push(i);
        }

        return op;
    }
}
