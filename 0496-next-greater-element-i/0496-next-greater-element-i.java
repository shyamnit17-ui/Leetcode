class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] arr) {
        HashMap<Integer,Integer> map= new HashMap<>();
        Stack<Integer> s = new Stack<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && s.peek() <= arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
               map.put(arr[i],-1);
            } else {
               map.put(arr[i],s.peek());
            }
            s.push(arr[i]);
        }
        int ans2[]=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            ans2[i]=map.get(nums1[i]);
        }
        return ans2;
    }
}