class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("C")) {
                s.pop();
            } else if (operations[i].equals("D")) {
                if (!s.isEmpty()) {
                    int top = s.peek(); 
                    s.push(2 * top);
                }
            }
            else if(operations[i].equals("+")){
                if (!s.isEmpty()) {
                    int top = s.peek();
                    s.pop();
                    int top2=s.peek();
                    s.push(top);
                    s.push(top+top2);
                }
            }
            else{
                String str = operations[i];
                int num = Integer.parseInt(str); 
                s.push(num);
            }
        }
        int ans=0;
        while(!s.isEmpty()){
            int top=s.peek();
            ans+=top;
            s.pop();
        }
        return ans;
    }
}