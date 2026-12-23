class Solution {
    public long appealSum(String s) {
       long dp[]=new long[s.length()+1];
       dp[0]=1;
       long last[]=new long[26];
        Arrays.fill(last, -1);
        last[s.charAt(0) - 'a'] = 0;
        for(int i=1;i<s.length();i++){
           char c=s.charAt(i);
           int j = (int) last[c - 'a'];   
            dp[i]=dp[i-1]+i-j;
            last[c-'a']=i;
        }
        long ans=0;
        for(int i=0;i<dp.length;i++){
            ans+=dp[i];
        }
        return ans;
    }
}