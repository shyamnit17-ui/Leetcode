class Solution {
    public int minDeletion(String s, int k) {
       int arr[]=new int[26];

        for(int i=0;i<s.length();i++){
           arr[s.charAt(i)-'a']++;
        }
        
        Arrays.sort(arr);
        int j=0;
        int ans=0;
        for(int i=25;i>=0;i--){
           if(j<k) {
            ans+=arr[i];
            j++;
           }
        }
        return s.length()-ans;   
    }
}