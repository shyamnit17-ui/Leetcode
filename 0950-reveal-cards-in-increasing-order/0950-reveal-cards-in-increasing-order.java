class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        Deque<Integer> deq= new ArrayDeque<>();
        deq.addLast(deck[deck.length-1]);
        for(int i=deck.length-2;i>=0;i--){
            int card=deck[i];
            int k=deq.size()-1;
            while(k-->0){
                int front=deq.peekFirst();
                deq.removeFirst();
                deq.addLast(front);
            }
            deq.addFirst(card);
        }
        int arr[]=new int[deq.size()];
        for(int i=0;i<arr.length;i++){
            arr[i]=deq.removeFirst();
        }
        return arr;
    }
}