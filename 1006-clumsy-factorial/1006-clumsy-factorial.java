class Solution {
    public int clumsy(int n) {
        int result=0;
        int counter=0;
        int multidivRes=n;
        for(int i=n-1;i>=1;i--){
            if(counter%4==0){
                multidivRes*=(i);
            }
            else if(counter%4==1){
                multidivRes/=(i);
            }
            else if(counter%4==2){
                result+=multidivRes;
                result+=i;
                multidivRes=0;
            }
            else if(counter%4==3){
                multidivRes=(-i);
            }
            counter++;
        }
        result=result+multidivRes;
        return result;
    }
}