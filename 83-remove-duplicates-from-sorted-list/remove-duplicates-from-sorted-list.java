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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null){
            return head;
        }

        ListNode temp=head;
        while(temp!=null){
            ListNode current=temp;
            while(current.next!=null){
                if(temp.val==current.next.val){
                    current.next=current.next.next;
                }
                else{
                    current=current.next;
                }
            }
            temp=temp.next;
        }
        return head;
    }
}