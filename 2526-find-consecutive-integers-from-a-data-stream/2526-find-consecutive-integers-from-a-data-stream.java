class DataStream {
    int count=0;
    int value;
    int k;

    public DataStream(int value, int k) {
        this.value = value;
        this.k = k;
    }

    public boolean consec(int num) {
        if(count<k-1){
            if(num==value){
                count++;
            }
            else{
                count=0;
            }
            return false;
        }
        else if(count>=k-1){
            if(num==value){
                count++;
            }
            else {
                count=0;
            }
            if(count>=k){
                return true;
            }
            else{
                return false;
            }
        }
        return false;
    }
}

/**
 * Your DataStream object will be instantiated and called as such:
 * DataStream obj = new DataStream(value, k);
 * boolean param_1 = obj.consec(num);
 */