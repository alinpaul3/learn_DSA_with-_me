class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() &&
                   (i == n || heights[i] < heights[stack.peek()])) {
                int top = stack.pop();
                int height = heights[top];
                int width;
                if (stack.isEmpty()) {
                    width = i;
                } else {
                    width = i - stack.peek() - 1;
                }
                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }
            if (i < n) {
                stack.push(i);
            }
        }
        return maxArea;
    }
}
