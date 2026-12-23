class Solution {
    public static boolean isVowel(char c){
        if(c==('a')||c=='e'||c=='i'||c=='o'||c=='u'){
            return true;
        }
        return false;
    }
    public long countVowels(String word) {
        long ans=0;

        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if(isVowel(c)){
                ans+=(i+1)*((long)word.length()-i);
            }
        }
        return ans;
    }
}