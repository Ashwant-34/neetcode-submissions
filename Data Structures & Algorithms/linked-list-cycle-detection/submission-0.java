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
    public boolean hasCycle(ListNode head) {
        ListNode x = head;
        ListNode y = head;
        while(x != null && x.next != null){
            y = y.next;
            x = x.next.next;
            if(x == y){
                return true;
            }
        }
        return false;
        
    }
}
