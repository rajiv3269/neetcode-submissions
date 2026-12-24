class Solution {
    public int largestRectangleArea(int[] heights) {
        // its easy just visualize the priblem priperly?
        // at any given bar check how far we can go back and front
        int start = 0;
        int area = 0;
        Stack<int[]> stack = new Stack<>();
        for (int i = 0; i < heights.length; i++) {
            start = i;
            if (stack.isEmpty()) {
                stack.push(new int[] {i, heights[i]});
                continue;
            }
            while (!stack.isEmpty()) {
                int[] pair = stack.peek();
                int stackIndex = pair[0];
                int stackElement = pair[1];
                if (heights[i] < stackElement) {
                    // that means we cannot extend index 0 to right
                    // so calculate area of 0th bar
                    pair = stack.pop();
                    stackIndex = pair[0];
                    stackElement = pair[1];
                    area = Math.max(area, stackElement * (i - stackIndex));
                    // ith index can be extended to the left since left of it is bigger
                    start = stackIndex;
                } else {
                    break;
                }
            }
            stack.push(new int[]{start, heights[i]});
        }

//process the left over inside the stack
// ideally its from back to front
        for (int[] pair : stack) {
            int stackIndex = pair[0];
            int stackElement = pair[1];
            area = Math.max(area,stackElement * (heights.length-stackIndex));
        }

        return area;
    }
}
