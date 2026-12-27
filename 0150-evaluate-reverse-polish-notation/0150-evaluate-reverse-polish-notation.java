class Solution {
    public static boolean isOperator(String str){
        if(str.equals("*")||str.equals("/")||str.equals("+")||str.equals("-")){
            return true;
        }
        return false;
    }
    public static int calculator(int a,int b,String str){
        if(str.equals("*")){
            return a*b;
        }
        else if(str.equals("/")){
            return a/b;
        }
        else if(str.equals("+")){
            return a+b;
        }
        else {
            return a-b;
        }
    }
    public int evalRPN(String[] tokens) {
        int ans=0;
        Stack<String> s = new Stack<>();
        for(int i=0;i<tokens.length;i++){
            if(!isOperator(tokens[i])){
                s.push(tokens[i]);
            }
            else{
                int top=Integer.parseInt(s.peek());
                s.pop();
                int top2=Integer.parseInt(s.peek());
                s.pop();
                Integer res=calculator(top2,top,tokens[i]);
                s.push(res.toString());
            }
        }
        ans=Integer.parseInt(s.peek());
        return ans;
    }
}