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
         ListNode curr=head;
        
         ArrayList<Integer> list= new ArrayList<>();
         while(curr!=null){
             ListNode curr2=curr;
            while(curr2!=null){
                if(curr2.val>curr.val){
                    break;
                }
                curr2=curr2.next;
            }
            if(curr2!=null){
                list.add(curr2.val);
            }
            else{
                list.add(0);
            }
            curr=curr.next;
         }
         int arr[]=new int[list.size()];
         for(int i=0;i<list.size();i++){
            arr[i]=list.get(i);
         }
         return arr;
    }
}