// Last updated: 12/1/2026, 1:48:29 PM
1class Solution {
2    public ListNode removeElements(ListNode head, int val) {
3        ListNode dummy = new ListNode(0);
4        dummy.next = head;
5
6        ListNode curr = dummy;
7        while(curr.next != null){
8            if (curr.next.val == val){
9                curr.next = curr.next.next;
10            } else {
11                curr = curr.next;
12            }
13        }
14
15        return dummy.next;
16    }
17}