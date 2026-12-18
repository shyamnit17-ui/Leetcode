/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode curr=headA;
        while(curr!=null){
           ListNode curr2=headB;
           if(curr==curr2){
            return curr;
           }
            while(curr2!=null){
                if(curr==curr2){
                    return curr;
                }
                curr2=curr2.next;
            }
            curr=curr.next;
        }
        return null;
    }
}