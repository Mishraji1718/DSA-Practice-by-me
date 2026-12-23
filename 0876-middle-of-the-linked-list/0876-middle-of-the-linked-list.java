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
    public ListNode middleNode(ListNode head) {
        // fast and slow pointer approach 
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
        // int length = 0;
        // ListNode temp = head;
        // while(temp != null){
        //     length++;
        //     temp = temp.next;
        // }
        // if(length == 1){
        //     return head;
        // }
        // if(length % 2 != 0){
        //     temp = head;
        //     for(int i = 0;i<length/2;i++){
        //         temp = temp.next;
        //     }
        //     return temp;
        // }
        // else {
        //     temp = head;
        //     for(int i = 0;i<length/2;i++){
        //         temp = temp.next;
        //     }
        //     return temp;
        // }
    }
}