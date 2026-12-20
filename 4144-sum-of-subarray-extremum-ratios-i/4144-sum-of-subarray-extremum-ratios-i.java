class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans=0;
         for(int i=0;i<nums.length;i++){
            double min=Integer.MAX_VALUE;
            double max=Integer.MIN_VALUE;
            for(int j=i;j<nums.length;j++){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
                ans+=max/min;
            }
        }
        return ans;
    }
}