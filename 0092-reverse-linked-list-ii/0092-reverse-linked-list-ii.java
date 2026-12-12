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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        ListNode current;
        int j = left;
        for (int i = 0; i<left-1; i++){
            prev = prev.next;
        }current = prev.next;
        while(j<right){
            ListNode to_move = current.next;
            current.next = current.next.next;
            to_move.next = prev.next;
            prev.next = to_move;
            j++;
        } return dummy.next;
    }
}