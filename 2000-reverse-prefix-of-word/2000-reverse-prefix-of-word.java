class Solution {
    public String reversePrefix(String word, char ch) {
        Stack<Character> s= new Stack<>();
        int j=0;
        boolean bool=false;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)!=ch){
                s.push(word.charAt(i));
            }
            else{
                s.push(word.charAt(i));
                bool=true;
                break;
            }
            j++;
        }
        if(!bool){
            return word;
        }
        StringBuilder ans = new StringBuilder();
        while(!s.isEmpty()){
           ans.append(s.pop());
        }
        for(int i=j+1;i<word.length();i++){
            ans.append(word.charAt(i));
        }
        return ans.toString();
    }
}