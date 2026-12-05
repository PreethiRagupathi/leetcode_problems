/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode tailA=headA;
        ListNode tailB=headB;
        int lenA=0;
        int lenB=0;
        while(tailA.next!=null){
            tailA=tailA.next;
            lenA++;
        }
        while(tailB.next!=null){
            tailB=tailB.next;
            lenB++;
        }
        if(tailA!=tailB){
            return null;
        }
        ListNode ptrA=headA;
        ListNode ptrB=headB;
        if(lenA>lenB){
            for(int i=0;i<lenA-lenB;i++)
            {
                ptrA=ptrA.next;
            }
        }
        else
        {
            for(int i=0;i<lenB-lenA;i++){
                ptrB=ptrB.next;
            }
        }
        while(ptrA!=ptrB){
            ptrA=ptrA.next;
            ptrB=ptrB.next;
        }
        return ptrA;

    }
}