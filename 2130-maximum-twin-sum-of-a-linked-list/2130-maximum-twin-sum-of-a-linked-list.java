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
    public int pairSum(ListNode head) {
        int ans = 0;
        ListNode l2 = new ListNode();
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode last = fast.next;
        ListNode prev = null;
        ListNode front = null;
        ListNode temp = slow.next;
        while(temp != null){
            front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        slow.next = last;
        temp = head;
        ListNode temp2 = slow.next;
        while(temp2 != null){
            ans = Math.max(ans,(temp.val+temp2.val));
            temp = temp.next;
            temp2 = temp2.next;
        }
        return ans;
    }
}