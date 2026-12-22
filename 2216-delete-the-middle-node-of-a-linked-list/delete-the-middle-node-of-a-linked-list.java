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
    public ListNode deleteMiddle(ListNode head) {
        ListNode ans = head;;
        int length = 0;
        ListNode temp = head;
        while(temp != null){
            length++;
            temp = temp.next;
        }
        if(length == 1){
            return null;
        }
        if(length == 2) {
            head.next = null;
            return head;
        }
        if(length % 2 != 0){
            temp = head;
            for(int i = 0;i<length/2;i++){
                temp = temp.next;
            }
            temp.val = temp.next.val;
            temp.next = temp.next.next;
            return head;
        }
        temp = head;
        for(int i = 0;i<length/2;i++){
            temp = temp.next;
        }
        temp.val = temp.next.val;
        temp.next = temp.next.next;
        return ans;
    }
}