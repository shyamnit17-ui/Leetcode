class Solution {
    public int minLights(int[] lights) {
        int diff[]=new int[lights.length+1];
        for(int i=0;i<lights.length;i++){
            if(lights[i]!=0){
                int k=Math.max(0,i-lights[i]);
                int m=Math.min(lights.length-1,i+lights[i]);
                diff[m+1]--;
                diff[k]++;
            }
        }
        int prefix[]=new int[lights.length];
        int ans=0;
        for(int i=0;i<prefix.length;i++){
            ans+=diff[i]; 
            prefix[i]=ans;
           
        }
        int counter=0;
        int ans2=0;
        for(int i=0;i<prefix.length;i++){
            if(prefix[i]==0){
                counter++;
            }
            else{
                ans2+=(counter+2)/3;
                counter=0;
            }
        }
        ans2+=(counter+2)/3;
        return ans2;
    }
}