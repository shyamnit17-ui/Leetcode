class Solution {
    public int[] nextGreaterElements(int[] arr) {
        int ans[] = new int[arr.length];
        Stack<Integer> s = new Stack<>();
        int n=arr.length;
        for (int i = 2*n - 1; i >= 0; i--) {
            int idx=i%n;
            while (!s.isEmpty() && s.peek() <= arr[idx]) {
                s.pop();
            }
            if (s.isEmpty()) {
                ans[idx] = -1;
            } else {
                ans[idx] = s.peek();
            }
            s.push(arr[idx]);
        }
        
       return ans;
    }
}