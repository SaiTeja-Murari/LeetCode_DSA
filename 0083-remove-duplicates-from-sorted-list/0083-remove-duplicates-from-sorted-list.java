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
        Set<Integer> see = new HashSet<>();
        ListNode current = head;
        ListNode runner = null;
        while (current != null){
            if (see.contains(current.val)){
                runner.next = current.next;
            }else{
                see.add(current.val);
                runner = current;
            }current = current.next;
        }return head;        
    }
}