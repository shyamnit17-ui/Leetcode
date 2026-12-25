class Solution {
       public boolean isBad(char a, char b) {
        return a != b &&
               Character.toLowerCase(a) == Character.toLowerCase(b);
    }

    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty() && isBad(st.peek(),ch)){
                st.pop();
            }
            else{
                st.push(ch);
            }
        }
        
        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}