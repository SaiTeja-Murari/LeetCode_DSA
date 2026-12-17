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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode first = l1;
        ListNode second = l2;
        ListNode third = new ListNode();
        ListNode dummy = third;
        int carry = 0;
        while (first != null || second != null){
            if (first != null && second != null){
                ListNode newNode = new ListNode(((first.val+second.val + carry)%10) );
                third.next = newNode;
                third = third.next;
                carry = ((first.val+second.val + carry)/10); 
            }else if(first != null && second == null){
                ListNode newNode = new ListNode((first.val+ carry)%10);
                third.next = newNode;
                third = third.next;
                carry = ((first.val+ carry)/10); 
            }else if(first == null && second != null){
                ListNode newNode = new ListNode((second.val+ carry)%10);
                third.next = newNode;
                third = third.next;
                carry = ((second.val+ carry)/10); 
            }          
            if (first != null ){
                first = first.next;
            }
            if ( second != null){
                second = second.next; 
            }
              
        }if (carry != 0){
                ListNode newNode = new ListNode(carry);
                third.next = newNode;
                third = third.next;
            }
        return dummy.next;
    }
}