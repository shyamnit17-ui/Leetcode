class Solution {
    public static boolean isPrime(int num){
        if(num<=1){
            return false;
        }
        for(int i=2;i<=(int)Math.sqrt(num);i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    public int minOperations(int[] nums) {
        int ans=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                if(isPrime(nums[i])){
                    continue;
                }
                else{
                    int k=nums[i];
                    while(!isPrime(k)){
                        k++;
                        ans++;
                    }
                }
            }
            else{
                if(!isPrime(nums[i])){
                    continue;
                }
                else{
                    int m=nums[i];
                    while(isPrime(m)){
                        m++;
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
}