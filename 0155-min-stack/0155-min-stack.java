class MinStack {
    
     ArrayList<Integer> list = new ArrayList<>();
     ArrayList<Integer> minlist= new ArrayList<>();
    public MinStack() {
        
    }
    
    public void push(int value) {
        list.add(value);
        if(minlist.size()==0){
            minlist.add(value);
        }
       else if(minlist.size()!=0&&value<=minlist.get(minlist.size()-1)){
            minlist.add(value);
        }
        
    }
    
    public void pop() {
       int top=list.get(list.size()-1);
       list.remove(list.size()-1);
       if(top<=minlist.get(minlist.size()-1)){
         minlist.remove(minlist.size()-1);
       }
    }
    
    public int top() {
        return list.get(list.size()-1);
    }
    
    public int getMin() {
        return minlist.get(minlist.size()-1);
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */