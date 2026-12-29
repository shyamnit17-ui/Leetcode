class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Stack<Integer> s= new Stack<>();
         Queue<Integer> queue = new ArrayDeque<>();
         int n=students.length;
         for(int i=0;i<students.length;i++){
            s.push(sandwiches[n-i-1]);
            queue.add(students[i]);
         }
         int counter=0;
         while(!s.isEmpty()){
            if(counter==queue.size()){
                   queue.size();
                break;
            } 
            if(s.peek()==queue.peek()){
                s.pop();
                queue.remove();
                counter=0;
            }
            else{
                int peak=queue.peek();
                queue.remove();
                queue.add(peak);
                counter++;
            }
           
         }
         return counter;
    }
}