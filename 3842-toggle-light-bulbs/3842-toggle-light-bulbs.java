class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean arr[]=new boolean[100];
        for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs.get(i)-1]==false){
                arr[bulbs.get(i)-1]=true;
            }
            else{
                arr[bulbs.get(i)-1]=false;
            }
        }
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<100;i++){
            if(arr[i]==true){
                list.add(i+1);
            }
        }
        return list;
    }
}