/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {
         Stack<ListNode> s = new Stack<>();
          ListNode prev=null;
        ListNode curr=head;
        ListNode temp=head;
        while(curr!=null){
            temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp; 
        }

         ArrayList<Integer> list= new ArrayList<>();
         while(prev!=null){
             while (!s.isEmpty() && s.peek().val <=prev.val) {
                s.pop();
            }
            if (s.isEmpty()) {
                list.add(0);
            } else {
                list.add(s.peek().val);
            }
            s.push(prev);
            prev=prev.next;
         }
           Collections.reverse(list);
         int arr[]=new int[list.size()];
         for(int i=0;i<list.size();i++){
            arr[i]=list.get(i);
         }
         return arr;
    }
}