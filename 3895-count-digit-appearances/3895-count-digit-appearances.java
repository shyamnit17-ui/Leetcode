class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int ans=0;
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            while(num>0){
                int digits=num%10;
                num/=10;
                if(digits==digit){
                    ans++;
                }
            }
        }
        return ans;
    }
}