class Solution {
    public int[] finalPrices(int[] arr) {
        Stack<Integer> s = new Stack<>();
        int ans[]=new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[s.peek()] > arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
               ans[i]=arr[i];
            } else {
               ans[i]=arr[i]-arr[s.peek()];
            }
            s.push(i);
        }
        return ans;
    }
}