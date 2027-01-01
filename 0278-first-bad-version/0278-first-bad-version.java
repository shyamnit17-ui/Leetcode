/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int start=1;
        int end=n;
        int ans=Integer.MAX_VALUE;
        if(n==1){
            return 1;
        }
        while(start<=end){
           int mid=end-(-start+end)/2;
           boolean bool=  isBadVersion(mid);
           if(start==end){
            if(bool==true){
                 ans=Math.min(ans,mid);
            }
              break;
           }
           if(bool==false){
              start=mid+1;
           }
           else{
            end=mid-1;
            ans=Math.min(ans,mid);
           }
        }
       
        return ans;
    }
}