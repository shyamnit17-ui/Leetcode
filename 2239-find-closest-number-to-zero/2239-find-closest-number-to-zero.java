class Solution {
    public int findClosestNumber(int[] nums) {
       int posmin=1000001;
       int negmin=-1000001;
        for(int i=0;i<nums.length;i++){
           if(nums[i]>0){
            posmin=Math.min(posmin,nums[i]);
           }
           if(nums[i]<=0){
            negmin=Math.max(negmin,nums[i]);
           }
        }
        if(posmin<Math.abs(negmin)){
            return posmin;
        }
        else if(Math.abs(negmin)==posmin){
            return posmin;
        }
        return negmin;
    }
}