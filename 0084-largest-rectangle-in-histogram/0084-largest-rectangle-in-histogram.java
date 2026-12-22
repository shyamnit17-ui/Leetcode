class Solution {
    public int largestRectangleArea(int[] heights) {
         

        int nsr[] = new int[heights.length];
        int nsl[] = new int[heights.length];
        Stack<Integer> s = new Stack<>();
        Stack<Integer> s2 = new Stack<>();
        for (int i = nsr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && heights[s.peek()] >= heights[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nsr[i] = heights.length;
            } else {
                nsr[i] = s.peek();
            }
            s.push(i);
        }
        for (int i = 0; i < nsl.length; i++) {
            while (!s2.isEmpty() && heights[s2.peek()] >= heights[i]) {
                s2.pop();
            }
            if (s2.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = s2.peek();
            }
            s2.push(i);
        }
        int maxArea = Integer.MIN_VALUE;
        for (int i = 0; i < nsr.length; i++) {
            maxArea = Math.max(maxArea, (nsr[i] - nsl[i] - 1) * heights[i]);
        }
        return maxArea;
    }
}