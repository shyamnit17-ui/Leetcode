class Solution {
    public int minOperations(int[] nums) {
       int right=3;
       int left=0;
       int count=0;
      if(nums[left]==0){
        for(int i=left;i<right;i++){
            if(nums[i]==0){
                nums[i]=1;
            }
           else if(nums[i]==1){
                nums[i]=0;
            }
        }
        count++;
      }
       while(right<nums.length){
           left++;
           right++;
           if(nums[left]==0){
            for(int i=left;i<right;i++){
            if(nums[i]==0){
                nums[i]=1;
            }
           else if(nums[i]==1){
                nums[i]=0;
            }
            }
            count++;
           }  
       }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                return -1;
            }
        }
        return count;
    }
}