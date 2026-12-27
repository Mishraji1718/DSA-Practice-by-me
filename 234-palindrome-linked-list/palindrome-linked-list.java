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
    public boolean isPalindrome(ListNode head) {
        ListNode  headtemp = head;
        ListNode temp = head;
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode prev = null;
        ListNode front = null;
        temp = slow.next;
        while(temp != null){
            front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        slow.next = prev;
        temp = slow.next;
        headtemp = head;
        while(temp != null){
            if(headtemp.val != temp.val){

                return false;
            }
            headtemp = headtemp.next;
            temp = temp.next;
        }
        return true;
    }
}