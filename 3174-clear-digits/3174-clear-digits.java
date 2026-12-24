class Solution {
    public static boolean isdigit(char c ){
        if(c=='0'||c=='1'||c=='2'||c=='3'||c=='4'||c=='5'||c=='6'||c=='7'||c=='8'||c=='9'){
            return true;
        }
        return false;
    }
    public String clearDigits(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(!isdigit(s.charAt(i))){
                st.push(s.charAt(i));
            }
            else{
                st.pop();
            }
        }
       StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
           ans.append(st.pop());
        }
        return  ans.reverse().toString();
    }
}