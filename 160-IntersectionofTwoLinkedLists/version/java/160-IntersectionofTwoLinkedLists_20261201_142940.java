// Last updated: 12/1/2026, 2:29:40 PM
1public class Solution {
2    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
3        ListNode pA = headA;
4        ListNode pB = headB;
5        while(pA != pB){
6            if (pA == null){
7                pA = headB;
8            } else {
9                pA = pA.next;
10            }
11            if (pB == null){
12                pB = headA;
13            } else {
14                pB = pB.next;
15            }
16        }
17        return pB;
18    }
19}