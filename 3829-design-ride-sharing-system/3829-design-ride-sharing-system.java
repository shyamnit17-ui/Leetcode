class RideSharingSystem {
    Queue<Integer> riders;
    Queue<Integer> drivers;
    public RideSharingSystem() {
        this.riders= new ArrayDeque<>();
        this.drivers= new ArrayDeque<>();
    }
    
    public void addRider(int riderId) {
        riders.add(riderId);
    }
    
    public void addDriver(int driverId) {
        drivers.add(driverId);
    }
    
    public int[] matchDriverWithRider() {
        int arr[]=new int[2];
        if(!drivers.isEmpty()&&!riders.isEmpty()){
            arr[0]=drivers.remove();
            arr[1]=riders.remove();
        }
        else{
            arr[0]=-1; 
            arr[1]=-1;
        }
        return arr;
    }
    
    public void cancelRider(int riderId) {
        Queue<Integer> temp= new ArrayDeque<>();
        while(!riders.isEmpty()){
            int x= riders.remove();
            if(x!=riderId){
                temp.add(x);
            }
           
        }
        while(!temp.isEmpty()){
            riders.add(temp.remove());
        }
    }
}

/**
 * Your RideSharingSystem object will be instantiated and called as such:
 * RideSharingSystem obj = new RideSharingSystem();
 * obj.addRider(riderId);
 * obj.addDriver(driverId);
 * int[] param_3 = obj.matchDriverWithRider();
 * obj.cancelRider(riderId);
 */