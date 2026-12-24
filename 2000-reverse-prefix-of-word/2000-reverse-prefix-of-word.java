class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder ans=new StringBuilder();
        int j=0;
        boolean bool=false;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)!=ch){
                ans.append(word.charAt(i));
            }
            else{
                ans.append(word.charAt(i));
                bool=true;
                break;
            }
            j++;
        }
        if(!bool){
            return word;
        }
        ans=ans.reverse();
         for(int i=j+1;i<word.length();i++){
            ans.append(word.charAt(i));
        }
        return ans.toString();
    }
}