class Solution {
    public String removeDuplicates(String st) {
        Stack<Character> s = new Stack<>();
        for(int i=0;i<st.length();i++){
           if(!s.isEmpty()&&s.peek()==st.charAt(i)){
                s.pop();
            } 
           else{
             s.push(st.charAt(i));
           } 
           
        }
        StringBuilder ans=new StringBuilder();
        while(!s.isEmpty()){
            ans.append(s.pop());
        }
        return ans.reverse().toString();
    }
}