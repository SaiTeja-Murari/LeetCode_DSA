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
    public ListNode partition(ListNode head, int x) {
        ListNode dummy1 = new ListNode(0);
        ListNode dummy2 = new ListNode(0);
        ListNode lesstail = dummy1;
        ListNode greattail = dummy2;
        ListNode current = head;
        while (current != null){
            if (current.val < x){
                lesstail.next = current;
                lesstail = current;
            }else{
                greattail.next = current;
                greattail = current;
            }
            current = current.next;
        }greattail.next = null;
        lesstail.next = dummy2.next;
        return dummy1.next;
        
    }
}